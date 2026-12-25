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

# [START dialogflow_v3_agents_generativesettings_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3.AgentsClient()


def update_generative_settings(
    project_id: str, location_id: str, agent_id: str
) -> None:
    """Update generative settings for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID (for example, 'global' or
          'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    # Use the regional endpoint when targeting a location other than global.
    agent_client = client
    if location_id != "global":
        agent_client = dialogflowcx_v3.AgentsClient(
            client_options={
                "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
            }
        )

    generative_settings_name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        "/generativeSettings"
    )

    generative_settings = dialogflowcx_v3.GenerativeSettings(
        name=generative_settings_name,
        language_code="en",
        knowledge_connector_settings=dialogflowcx_v3.GenerativeSettings.KnowledgeConnectorSettings(
            business="Example Business",
            agent="Support Assistant",
            agent_identity="Virtual Representative",
            business_description="Support services for customer inquiries",
            agent_scope="Resolve general product questions",
            disable_data_store_fallback=False,
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["knowledge_connector_settings"])

    try:
        response = agent_client.update_generative_settings(
            generative_settings=generative_settings,
            update_mask=update_mask,
        )
        print(f"Updated generative settings: {response.name}")
        print(f"Language code: {response.language_code}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: UpdateGenerativeSettings failed for project={project_id}, "
            f"location={location_id}, agent_id={agent_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_agents_generativesettings_update]