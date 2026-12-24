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

# [START dialogflow_v3beta1_agents_agentvalidationresult_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.AgentsClient()


def get_agent_validation_result(project_id: str, location_id: str, agent_id: str) -> None:
    """Get the validation result for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        agent_id: The server-generated ID of the Dialogflow CX agent. Read this from an existing agent resource.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/validationResult"

    # Regional endpoints must match the agent location.
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        agents_client = dialogflowcx_v3beta1.AgentsClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        agents_client = client

    request = dialogflowcx_v3beta1.GetAgentValidationResultRequest(
        name=name,
    )

    try:
        response = agents_client.get_agent_validation_result(request=request)
        print(f"Validation result name: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetAgentValidationResult request failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_agents_agentvalidationresult_get]