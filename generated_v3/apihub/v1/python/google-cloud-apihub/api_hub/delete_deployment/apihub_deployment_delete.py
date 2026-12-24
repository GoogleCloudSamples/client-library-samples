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

# [START apihub_v1_apihub_deployment_delete]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def delete_deployment(project_id: str, location_id: str, deployment_id: str) -> None:
    """Deletes an existing deployment from API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        deployment_id: The ID of the deployment to delete (for example, 'example-deployment-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}"

    try:
        client.delete_deployment(name=name)
        print(f"Deleted deployment: {name}")
    except google.api_core.exceptions.NotFound:
        print(
            f"error: deployment not found: project_id={project_id} location_id={location_id} deployment_id={deployment_id}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete deployment: project_id={project_id} location_id={location_id} deployment_id={deployment_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_deployment_delete]