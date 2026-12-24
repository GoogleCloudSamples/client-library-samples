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

# [START infra_manager_v1_config_deployment_get]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def get_deployment(project_id: str, location_id: str, deployment_id: str) -> None:
    """Retrieves details of an existing deployment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        deployment_id: ID of the deployment (for example, 'example-deployment-id').
    """
    # Build the deployment resource path.
    name = f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}"

    try:
        response = client.get_deployment(name=name)
        print(f"Deployment name: {response.name}")
        print(f"Deployment state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get deployment '{deployment_id}' in project '{project_id}' and location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_deployment_get]