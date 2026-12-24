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

# [START dialogflow_v3beta1_deployments_deployments_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def list_deployments(
    project_id: str, location_id: str, agent_id: str, environment_id: str
) -> None:
    """Lists deployments in a Dialogflow CX environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        environment_id: The ID of the Dialogflow CX environment (for example,
          'draft' or an environment UUID).
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/environments/{environment_id}"
    )

    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    deployments_client = dialogflowcx_v3beta1.DeploymentsClient(
        client_options=client_options
    )

    request = dialogflowcx_v3beta1.ListDeploymentsRequest(
        parent=parent,
    )

    try:
        response = deployments_client.list_deployments(request=request)
        deployments = list(response)
        if not deployments:
            print(f"No deployments found for environment: {environment_id}")
        else:
            for deployment in deployments:
                print(f"Deployment name: {deployment.name}")
                print(f"Deployment state: {deployment.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListDeployments request failed for environment {environment_id} "
            f"in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_deployments_deployments_list]