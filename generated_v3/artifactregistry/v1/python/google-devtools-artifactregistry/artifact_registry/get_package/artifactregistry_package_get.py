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

# [START artifactregistry_v1_artifactregistry_package_get]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1

client = artifactregistry_v1.ArtifactRegistryClient()


def get_package(
    project_id: str, location_id: str, repository_id: str, package_id: str
) -> None:
    """Retrieves a package from an Artifact Registry repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The regional or multi-regional location of the repository.
        repository_id: The repository identifier.
        package_id: The package identifier.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/packages/{package_id}"
    )

    request = artifactregistry_v1.GetPackageRequest(name=name)

    try:
        response = client.get_package(request=request)
        print(f"Retrieved package: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the package exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetPackage request failed for package {package_id} "
            f"in repository {repository_id}, location {location_id}, "
            f"project {project_id}: {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1_artifactregistry_package_get]