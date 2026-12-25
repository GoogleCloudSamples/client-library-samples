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

# [START artifactregistry_v1beta2_artifactregistry_tag_delete]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1beta2

client = artifactregistry_v1beta2.ArtifactRegistryClient()


def delete_tag(
    project_id: str,
    location_id: str,
    repository_id: str,
    package_id: str,
    tag_id: str,
) -> None:
    """Use the delete_tag method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the repository.
        repository_id: The caller-specified Artifact Registry repository ID.
        package_id: The package ID within the repository.
        tag_id: The caller-specified tag ID to delete.
    """
    try:
        tag_name = client.tag_path(
            project_id, location_id, repository_id, package_id, tag_id
        )
        client.delete_tag(name=tag_name)
        print(f"Deleted tag: {tag_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the tag exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: Failed to delete tag {tag_id} in package {package_id}, "
            f"repository {repository_id}, location {location_id}, "
            f"project {project_id}: {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1beta2_artifactregistry_tag_delete]