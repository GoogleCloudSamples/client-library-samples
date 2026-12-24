# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START bigtable_v2_bigtableinstanceadmin_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2
from google.iam.v1 import iam_policy_pb2
from google.iam.v1 import policy_pb2
from google.protobuf import field_mask_pb2


def set_iam_policy(project_id: str, instance_id: str, project_number: str) -> None:
    """Sets the IAM policy for a Bigtable instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the Bigtable instance.
        project_number: The Google Cloud project number.
    """
    client = bigtable_admin_v2.BigtableInstanceAdminClient()
    resource = f"projects/{project_id}/instances/{instance_id}"

    try:
        # Retrieve the existing policy to obtain the current etag.
        current_policy = client.get_iam_policy(resource=resource)

        # Retain the etag to prevent concurrent update conflicts.
        policy = policy_pb2.Policy(
            etag=current_policy.etag,
            bindings=[
                policy_pb2.Binding(
                    role="roles/bigtable.reader",
                    members=[
                        f"serviceAccount:{project_number}-compute@developer.gserviceaccount.com"
                    ],
                )
            ],
        )
        update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

        request = iam_policy_pb2.SetIamPolicyRequest(
            resource=resource,
            policy=policy,
            update_mask=update_mask,
        )
        response = client.set_iam_policy(request=request)

        print(f"Set IAM policy for resource: {resource}")
        print(f"Updated etag: {response.etag.hex()}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to set IAM policy for project_id={project_id} "
            f"instance_id={instance_id} resource={resource}: {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtableinstanceadmin_set_iam_policy]