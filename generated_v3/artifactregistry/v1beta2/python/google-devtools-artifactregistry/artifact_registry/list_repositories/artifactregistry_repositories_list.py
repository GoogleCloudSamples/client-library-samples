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

# [START artifactregistry_v1beta2_artifactregistry_repositories_list]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1beta2

client = artifactregistry_v1beta2.ArtifactRegistryClient()


def list_repositories(project_id: str, location_id: str) -> None:
    """Lists Artifact Registry repositories in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the Artifact
          Registry repositories (for example, us-central1).
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = artifactregistry_v1beta2.ListRepositoriesRequest(
        parent=parent,
    )

    try:
        response = client.list_repositories(request=request)
        for repository in response:
            print(f"Repository: {repository.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListRepositories request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1beta2_artifactregistry_repositories_list]