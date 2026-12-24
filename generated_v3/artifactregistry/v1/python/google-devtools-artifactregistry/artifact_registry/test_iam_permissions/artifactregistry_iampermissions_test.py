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

# [START artifactregistry_v1_artifactregistry_test_iam_permissions]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1


def test_iam_permissions(
    project_id: str, location_id: str, repository_id: str
) -> None:
    """Test IAM permissions on an Artifact Registry repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the repository.
        repository_id: The ID of the repository to test permissions on.
    """
    client = artifactregistry_v1.ArtifactRegistryClient()

    permissions = [
        "artifactregistry.repositories.get",
        "artifactregistry.repositories.getIamPolicy",
    ]
    resource = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    try:
        response = client.test_iam_permissions(
            request={
                "resource": resource,
                "permissions": permissions,
            }
        )
        print(f"Allowed permissions: {response.permissions}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: TestIamPermissions request failed for repository {repository_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1_artifactregistry_test_iam_permissions]