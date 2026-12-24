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

# [START servicedirectory_v1_registrationservice_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import servicedirectory_v1
from google.iam.v1 import iam_policy_pb2
from google.protobuf import field_mask_pb2

client = servicedirectory_v1.RegistrationServiceClient()


def set_iam_policy(project_id: str, location_id: str, namespace_id: str) -> None:
    """Sets the IAM policy on a Service Directory namespace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the namespace.
        namespace_id: The resource ID of the Service Directory namespace.
    """
    resource = client.namespace_path(project_id, location_id, namespace_id)

    try:
        current_policy = client.get_iam_policy(
            request=iam_policy_pb2.GetIamPolicyRequest(resource=resource)
        )

        current_policy.bindings.add(
            role="roles/servicedirectory.viewer",
            members=[f"serviceAccount:{project_id}@appspot.gserviceaccount.com"],
        )

        policy = current_policy
        update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

        request = iam_policy_pb2.SetIamPolicyRequest(
            resource=resource,
            policy=policy,
            update_mask=update_mask,
        )

        response = client.set_iam_policy(request=request)
        print(f"Applied IAM policy successfully. ETag: {response.etag}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to set IAM policy on project={project_id} location={location_id} namespace={namespace_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END servicedirectory_v1_registrationservice_set_iam_policy]