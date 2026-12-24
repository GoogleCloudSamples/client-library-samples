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

# [START dialogflow_v3beta1_agents_generativesettings_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def get_generative_settings(project_id: str, location_id: str, agent_id: str) -> None:
    """Retrieves generative settings for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the agent is hosted (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, 'example-agent-id').
    """
    # Regional endpoints are required for locations other than global
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        agents_client = dialogflowcx_v3beta1.AgentsClient(client_options=client_options)
    else:
        agents_client = dialogflowcx_v3beta1.AgentsClient()

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/generativeSettings"
    language_code = "en"

    request = dialogflowcx_v3beta1.GetGenerativeSettingsRequest(
        name=name,
        language_code=language_code,
    )

    try:
        response = agents_client.get_generative_settings(request=request)
        print(f"Retrieved generative settings: {response.name}")
        print(f"Language code: {response.language_code}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get generative settings for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_agents_generativesettings_get]