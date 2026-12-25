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

# [START apihub_v1_apihub_deployments_list]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def list_deployments(project_id: str, location_id: str) -> None:
    """Lists deployments in a given project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location for the API Hub (for example, 'us-central1' or 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = apihub_v1.ListDeploymentsRequest(
        parent=parent,
    )

    try:
        response = client.list_deployments(request=request)
        for deployment in response:
            print(f"Resource ID: {deployment.name}")
            print(f"Display Name: {deployment.display_name}")
            print(f"Creation Date: {deployment.create_time}")
            print(f"Endpoints: {', '.join(deployment.endpoints)}")
            print(f"Resource URI: {deployment.resource_uri}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list deployments in project_id={project_id} location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_deployments_list]