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

# [START dialogflow_v3_entitytypes_entitytype_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_entity_type(
    project_id: str, location_id: str, agent_id: str, entity_type_id: str
) -> None:
    """Retrieves the specified Dialogflow CX entity type.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        agent_id: ID of the Agent (for example, 'example-agent-id')
        entity_type_id: ID of the EntityType (for example, 'example-entitytype-id')
    """
    api_endpoint = (
        "dialogflow.googleapis.com"
        if location_id == "global"
        else f"{location_id}-dialogflow.googleapis.com"
    )
    client = dialogflowcx_v3.EntityTypesClient(
        client_options={"api_endpoint": api_endpoint}
    )

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/entityTypes/{entity_type_id}"

    request = dialogflowcx_v3.GetEntityTypeRequest(
        name=name,
    )

    try:
        response = client.get_entity_type(request=request)
        print(f"Entity type display name: {response.display_name}")
        print(f"Entity type name: {response.name}")
        print(f"Entities count: {len(response.entities)}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get entity type project_id={project_id} location_id={location_id} agent_id={agent_id} entity_type_id={entity_type_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_entitytypes_entitytype_get]