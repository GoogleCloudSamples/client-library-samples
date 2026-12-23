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

# [START artifactregistry_v1_artifactregistry_dockerimage_get]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1

client = artifactregistry_v1.ArtifactRegistryClient()


def get_docker_image(
    project_id: str, location_id: str, repository_id: str, docker_image_id: str
) -> None:
    """Retrieves metadata for a Docker image in Artifact Registry.

    Args:
        project_id: The Google Cloud project ID hosting the repository.
        location_id: The location of the repository (for example, 'us-central1'
          or 'us').
        repository_id: The ID of the Artifact Registry Docker repository.
        docker_image_id: The Docker image identifier formatted as
          '{image_name}@{digest}' (for example,
          'example-image@sha256:e9954c1fc875017be1c3e36eca16be2d9e9bccc4bf072163515467d6a823c7cf').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/repositories/{repository_id}/dockerImages/{docker_image_id}"
    )

    request = artifactregistry_v1.GetDockerImageRequest(
        name=name,
    )

    try:
        response = client.get_docker_image(request=request)
        print(f"Image name: {response.name}")
        print(f"Image URI: {response.uri}")
        print(f"Upload time: {response.upload_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get Docker image project_id={project_id}"
            f" location_id={location_id} repository_id={repository_id}"
            f" docker_image_id={docker_image_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END artifactregistry_v1_artifactregistry_dockerimage_get]