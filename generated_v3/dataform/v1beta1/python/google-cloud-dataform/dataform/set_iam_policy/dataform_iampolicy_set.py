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

# [START dataform_v1beta1_dataform_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1
from google.iam.v1 import iam_policy_pb2, policy_pb2
from google.protobuf import field_mask_pb2

client = dataform_v1beta1.DataformClient()


def set_iam_policy(
    project_id: str, location_id: str, repository_id: str, member: str
) -> None:
    """Use the set_iam_policy method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataform location ID.
        repository_id: The ID of the Dataform repository.
        member: The principal to receive the IAM role binding, prefixed with an IAM identity type such as 'serviceAccount:' or 'user:'.
    """
    resource = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )
    policy = policy_pb2.Policy(
        bindings=[
            policy_pb2.Binding(
                role="roles/dataform.viewer",
                members=[member],
            )
        ]
    )
    update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

    request = iam_policy_pb2.SetIamPolicyRequest(
        resource=resource,
        policy=policy,
        update_mask=update_mask,
    )

    try:
        response = client.set_iam_policy(request=request)
        print(f"Set IAM policy for repository: {resource}")
        print(f"Policy version: {response.version}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SetIamPolicy request failed for repository {repository_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_set_iam_policy]