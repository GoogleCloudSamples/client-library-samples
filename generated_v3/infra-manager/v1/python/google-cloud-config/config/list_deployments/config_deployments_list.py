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

# [START infra_manager_v1_config_deployments_list]
import sys

from google.api_core import exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def list_deployments(project_id: str, location_id: str) -> None:
    """Lists Infrastructure Manager deployments in a specified project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = config_v1.ListDeploymentsRequest(parent=parent)

    try:
        deployments = client.list_deployments(request=request)
        for deployment in deployments:
            print(f"Deployment name: {deployment.name}")
            print(f"Create time: {deployment.create_time}")
            print(f"Update time: {deployment.update_time}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list deployments for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_deployments_list]