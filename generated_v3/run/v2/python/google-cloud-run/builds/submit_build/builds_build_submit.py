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

# [START run_v2_builds_submit_build]
import sys

import google.api_core.exceptions
from google.cloud import run_v2

client = run_v2.BuildsClient()


def submit_build(project_id: str, location_id: str) -> None:
    """Submits a build request to Google Cloud Run.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region for the build (for example, 'us-central1' or 'global').
    """
    storage_source = run_v2.StorageSource(
        bucket=f"{project_id}-run-source",
        object_="source.tar.gz",
    )
    image_uri = (
        f"{location_id}-docker.pkg.dev/{project_id}/example-repo/example-image:latest"
    )
    parent = f"projects/{project_id}/locations/{location_id}"
    docker_build = run_v2.SubmitBuildRequest.DockerBuild()

    request = run_v2.SubmitBuildRequest(
        parent=parent,
        storage_source=storage_source,
        image_uri=image_uri,
        docker_build=docker_build,
    )

    try:
        response = client.submit_build(request=request)
        print(f"Base image URI: {response.base_image_uri}")
        print(f"Build operation: {response.build_operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to submit build in project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END run_v2_builds_submit_build]