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

# [START infra_manager_v1_config_deployment_delete]
import sys

from google.api_core import exceptions
from google.cloud import config_v1


def delete_deployment(project_id: str, location_id: str, deployment_id: str) -> None:
    """Deletes a deployment resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        deployment_id: The user-specified ID of the deployment to delete (for example, 'example-deployment').
    """
    client = config_v1.ConfigClient()
    name = f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}"

    try:
        request = config_v1.DeleteDeploymentRequest(name=name, force=True)
        operation = client.delete_deployment(request=request)
        response = operation.result()
        print(f"Deleted deployment: {response.name}")
        if response.create_time:
            print(f"Create Time: {response.create_time}")
        print(f"State: {response.state.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete deployment {deployment_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_deployment_delete]