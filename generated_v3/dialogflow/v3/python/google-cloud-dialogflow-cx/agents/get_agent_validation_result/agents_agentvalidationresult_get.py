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

# [START dialogflow_v3_agents_agentvalidationresult_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_agent_validation_result(
    project_id: str, location_id: str, agent_id: str
) -> None:
    """Retrieves the validation result of a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the agent (for example, 'global' or 'us-central1').
        agent_id: The server-generated unique ID of the Dialogflow CX agent.
    """
    api_endpoint = (
        "dialogflow.googleapis.com"
        if location_id == "global"
        else f"{location_id}-dialogflow.googleapis.com"
    )
    client = dialogflowcx_v3.AgentsClient(
        client_options={"api_endpoint": api_endpoint}
    )

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/validationResult"

    request = dialogflowcx_v3.GetAgentValidationResultRequest(name=name)

    try:
        response = client.get_agent_validation_result(request=request)
        print(f"Validation result name: {response.name}")
        print(f"Flow validation results count: {len(response.flow_validation_results)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get agent validation result for project={project_id} location={location_id} agent={agent_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_agents_agentvalidationresult_get]