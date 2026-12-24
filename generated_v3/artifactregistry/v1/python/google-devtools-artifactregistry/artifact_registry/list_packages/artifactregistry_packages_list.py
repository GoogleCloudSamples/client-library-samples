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

# [START artifactregistry_v1_artifactregistry_packages_list]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1

client = artifactregistry_v1.ArtifactRegistryClient()


def list_packages(project_id: str, location_id: str, repository_id: str) -> None:
    """Use the list_packages method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the repository.
        repository_id: The caller-chosen identifier of the Artifact Registry repository.
    """
    parent = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"

    request = artifactregistry_v1.ListPackagesRequest(parent=parent)

    try:
        packages = client.list_packages(request=request)
        for package in packages:
            print(f"Package: {package.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the repository exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListPackages request failed for repository {repository_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1_artifactregistry_packages_list]