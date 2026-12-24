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

# [START artifactregistry_v1_artifactregistry_tag_update]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1
from google.protobuf import field_mask_pb2

client = artifactregistry_v1.ArtifactRegistryClient()


def update_tag(
    project_id: str,
    location_id: str,
    repository_id: str,
    package_id: str,
    tag_id: str,
) -> None:
    """Updates an Artifact Registry tag to point to a specified version.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The region or location where the repository is hosted (for
          example, 'us-central1').
        repository_id: The ID or name of the repository.
        package_id: The name or ID of the package.
        tag_id: The ID or name of the tag to update.
    """
    version_id = "2.0.0"
    tag = artifactregistry_v1.Tag(
        name=(
            f"projects/{project_id}/locations/{location_id}/repositories/"
            f"{repository_id}/packages/{package_id}/tags/{tag_id}"
        ),
        version=(
            f"projects/{project_id}/locations/{location_id}/repositories/"
            f"{repository_id}/packages/{package_id}/versions/{version_id}"
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["version"])

    try:
        response = client.update_tag(tag=tag, update_mask=update_mask)
        print(f"Updated tag: {response.name}")
        print(f"Assigned version: {response.version}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update tag {tag_id} in package {package_id} "
            f"(project={project_id}, location={location_id}, repository={repository_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END artifactregistry_v1_artifactregistry_tag_update]