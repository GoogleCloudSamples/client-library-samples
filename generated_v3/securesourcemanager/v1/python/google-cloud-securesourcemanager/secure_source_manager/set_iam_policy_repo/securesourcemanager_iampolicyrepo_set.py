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

# [START securesourcemanager_v1_securesourcemanager_set_iam_policy_repo]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1
from google.iam.v1 import iam_policy_pb2
from google.iam.v1 import policy_pb2
from google.protobuf import field_mask_pb2


def set_iam_policy_repo(project_id: str, location_id: str, repository_id: str) -> None:
    """Sets the IAM policy for a repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the repository is located.
        repository_id: The ID of the repository on which to set the IAM policy.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    resource = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )
    policy = policy_pb2.Policy(
        bindings=[
            policy_pb2.Binding(
                role="roles/securesourcemanager.repoReader",
                members=[
                    f"serviceAccount:{project_id}@appspot.gserviceaccount.com"
                ],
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
        response = client.set_iam_policy_repo(request=request)
        print(f"Updated policy for repository: {response.etag}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to set IAM policy for repository={repository_id} "
            f"project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_set_iam_policy_repo]