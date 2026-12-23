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

# [START dialogflow_v3_deployments_deployments_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def list_deployments(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Lists deployments for a Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID where the Dialogflow CX resources are hosted.
        agent_id: The ID of the Dialogflow CX agent.
        environment_id: The ID of the Dialogflow CX environment.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/agents/{agent_id}/environments/{environment_id}"
    )

    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        client = dialogflowcx_v3.DeploymentsClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        client = dialogflowcx_v3.DeploymentsClient()

    request = dialogflowcx_v3.ListDeploymentsRequest(
        parent=parent,
    )

    try:
        response = client.list_deployments(request=request)
        deployments = list(response)
        for deployment in deployments:
            print(f"Deployment name: {deployment.name}")
            print(f"Deployment state: {deployment.state.name}")
        if not deployments:
            print(f"No deployments found for environment: {environment_id}")
    except google.api_core.exceptions.NotFound as err:
        print(
            f"Error: Check that the resource exists and the ID is correct: {err}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"Error: ListDeployments request failed for environment {environment_id} under agent {agent_id} in location {location_id} and project {project_id}: {err}",
            file=sys.stderr,
        )
# [END dialogflow_v3_deployments_deployments_list]