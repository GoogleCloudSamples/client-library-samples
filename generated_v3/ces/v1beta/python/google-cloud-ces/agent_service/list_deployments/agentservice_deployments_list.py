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

# [START ces_v1beta_agentservice_deployments_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def list_deployments(project_id: str, location_id: str, app_id: str) -> None:
    """Lists deployments for a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'us').
        app_id: The ID of the parent CES app (for example, 'example-app-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1beta.ListDeploymentsRequest(parent=parent)

    try:
        page_result = client.list_deployments(request=request)
        for deployment in page_result:
            print(f"Deployment name: {deployment.name}")
            print(f"Display name: {deployment.display_name}")
            print(f"Create time: {deployment.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list deployments (project_id={project_id}, location_id={location_id}, app_id={app_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_deployments_list]