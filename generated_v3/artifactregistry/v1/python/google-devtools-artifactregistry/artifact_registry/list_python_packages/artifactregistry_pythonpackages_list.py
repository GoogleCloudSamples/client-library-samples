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

# [START artifactregistry_v1_artifactregistry_pythonpackages_list]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1


def list_python_packages(
    project_id: str, location_id: str, repository_id: str
) -> None:
    """Lists Python packages in a specified Artifact Registry repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the repository.
        repository_id: The ID of the Artifact Registry repository containing the
          Python packages.
    """
    client = artifactregistry_v1.ArtifactRegistryClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    request = artifactregistry_v1.ListPythonPackagesRequest(
        parent=parent,
    )

    try:
        response = client.list_python_packages(request=request)
        count = 0
        for package in response:
            print(f"Package: {package.name}")
            count += 1
        if count == 0:
            print(f"No Python packages found in repository {repository_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the repository exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListPythonPackages request failed for repository {repository_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1_artifactregistry_pythonpackages_list]