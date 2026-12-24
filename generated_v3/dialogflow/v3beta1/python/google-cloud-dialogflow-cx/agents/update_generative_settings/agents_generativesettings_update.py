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

# [START dialogflow_v3beta1_agents_generativesettings_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3beta1.AgentsClient()


def update_generative_settings(
    project_id: str, location_id: str, agent_id: str
) -> None:
    """Updates generative settings for a Dialogflow CX agent.

    Args:
        project_id: The ID of the Google Cloud project that contains the agent.
        location_id: The location of the Dialogflow CX agent. For example, 'global' or 'us-central1'.
        agent_id: The unique identifier of the Dialogflow CX agent.
    """
    generative_settings = dialogflowcx_v3beta1.GenerativeSettings(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/generativeSettings",
        language_code="en",
        knowledge_connector_settings=dialogflowcx_v3beta1.GenerativeSettings.KnowledgeConnectorSettings(
            business_description="Example business selling freshly roasted coffee beans"
        ),
    )
    update_mask = field_mask_pb2.FieldMask(
        paths=["knowledge_connector_settings.business_description"]
    )

    if location_id != "global":
        agent_client = dialogflowcx_v3beta1.AgentsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        agent_client = client

    try:
        response = agent_client.update_generative_settings(
            generative_settings=generative_settings,
            update_mask=update_mask,
        )
        print(f"Updated generative settings: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateGenerativeSettings request failed for agent {agent_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_agents_generativesettings_update]