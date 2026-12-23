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

# [START artifactregistry_v1beta2_artifactregistry_tag_create]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1beta2


def create_tag(
    project_id: str,
    location_id: str,
    repository_id: str,
    package_id: str,
    tag_id: str,
    version_id: str,
) -> None:
    """Creates a tag for a package version in Artifact Registry.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The regional location of the repository.
        repository_id: The Artifact Registry repository ID.
        package_id: The package ID within the repository.
        tag_id: The ID of the tag to create.
        version_id: The ID of the existing version to tag.
    """
    client = artifactregistry_v1beta2.ArtifactRegistryClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/packages/{package_id}"
    )
    version_name = f"{parent}/versions/{version_id}"

    tag = artifactregistry_v1beta2.Tag(
        version=version_name,
    )

    request = artifactregistry_v1beta2.CreateTagRequest(
        parent=parent,
        tag_id=tag_id,
        tag=tag,
    )

    try:
        response = client.create_tag(request=request)
        print(f"Created tag: {response.name}")
        print(f"Version: {response.version}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create tag {tag_id} in "
            f"projects/{project_id}/locations/{location_id}/"
            f"repositories/{repository_id}/packages/{package_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END artifactregistry_v1beta2_artifactregistry_tag_create]