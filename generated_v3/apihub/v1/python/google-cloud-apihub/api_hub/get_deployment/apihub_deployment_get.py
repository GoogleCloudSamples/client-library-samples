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

# [START apihub_v1_apihub_deployment_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def get_deployment(project_id: str, location_id: str, deployment_id: str) -> None:
    """Retrieves an API Hub deployment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the API Hub deployment is hosted.
        deployment_id: The ID of the deployment to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}"

    request = apihub_v1.GetDeploymentRequest(
        name=name,
    )

    try:
        response = client.get_deployment(request=request)
        print(f"Deployment name: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
        print(f"Resource URI: {response.resource_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get deployment {deployment_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_deployment_get]