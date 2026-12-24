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

# [START bigtable_v2_bigtabletableadmin_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2
from google.iam.v1 import iam_policy_pb2
from google.protobuf import field_mask_pb2


def set_iam_policy(project_id: str, instance_id: str, table_id: str) -> None:
    """Sets the IAM policy for a Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the Cloud Bigtable instance.
        table_id: The ID of the Cloud Bigtable table.
    """
    client = bigtable_admin_v2.BigtableTableAdminClient()
    resource = f"projects/{project_id}/instances/{instance_id}/tables/{table_id}"
    update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

    try:
        # Retrieve the current policy to preserve its etag (intentional exception to
        # single-target rules to prevent concurrency conflicts).
        policy = client.get_iam_policy(resource=resource)
        binding = policy.bindings.add()
        binding.role = "roles/bigtable.reader"
        binding.members.append(
            f"serviceAccount:{project_id}@appspot.gserviceaccount.com"
        )

        request = iam_policy_pb2.SetIamPolicyRequest(
            resource=resource,
            policy=policy,
            update_mask=update_mask,
        )
        response = client.set_iam_policy(request=request)
        print(f"Set IAM policy successfully for {resource}: {response.etag}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to set IAM policy for project={project_id} "
            f"instance={instance_id} table={table_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_set_iam_policy]