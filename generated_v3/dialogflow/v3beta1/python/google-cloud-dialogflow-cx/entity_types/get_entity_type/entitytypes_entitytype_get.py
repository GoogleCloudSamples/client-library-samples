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

# [START dialogflow_v3beta1_entitytypes_entitytype_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def get_entity_type(
    project_id: str, location_id: str, agent_id: str, entity_type_id: str
) -> None:
    """Retrieves the specified entity type.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX Agent.
        entity_type_id: The server-generated ID of the EntityType.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com:443"
        }
    client = dialogflowcx_v3beta1.EntityTypesClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/entityTypes/{entity_type_id}"

    request = dialogflowcx_v3beta1.GetEntityTypeRequest(
        name=name,
    )

    try:
        response = client.get_entity_type(request=request)
        print(f"Retrieved entity type: {response.display_name}")
        print(f"Resource name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get entity type {entity_type_id} in project "
            f"{project_id}, location {location_id}, agent {agent_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_entitytypes_entitytype_get]