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

# [START artifactregistry_v1beta2_artifactregistry_tag_update]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1beta2
from google.protobuf import field_mask_pb2

client = artifactregistry_v1beta2.ArtifactRegistryClient()


def update_tag(
    project_id: str,
    location_id: str,
    repository_id: str,
    package_id: str,
    tag_id: str,
    version_id: str,
) -> None:
    """Use the update_tag method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Artifact Registry repository.
        repository_id: The caller-chosen identifier of the Artifact Registry repository.
        package_id: The package name or identifier within the repository.
        tag_id: The caller-chosen identifier of the tag to update.
        version_id: The identifier or digest of the version to associate with the tag.
    """
    tag_name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/packages/{package_id}/tags/{tag_id}"
    )
    version_name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/packages/{package_id}/versions/{version_id}"
    )

    tag = artifactregistry_v1beta2.Tag(name=tag_name, version=version_name)
    update_mask = field_mask_pb2.FieldMask(paths=["version"])

    try:
        response = client.update_tag(tag=tag, update_mask=update_mask)
        print(f"Updated tag: {response.name}")
        print(f"Version: {response.version}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateTag request failed for tag {tag_id} on package {package_id} "
            f"in repository {repository_id} in project {project_id} (location: {location_id}): {e}",
            file=sys.stderr,
        )
# [END artifactregistry_v1beta2_artifactregistry_tag_update]