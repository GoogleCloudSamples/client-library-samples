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

# [START dialogflow_v3beta1_entitytypes_entitytype_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_entity_type(
    project_id: str, location_id: str, agent_id: str, entity_type_id: str
) -> None:
    """Updates an existing Dialogflow CX entity type.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent.
        entity_type_id: The unique identifier of the entity type to update.
    """
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        client = dialogflowcx_v3beta1.EntityTypesClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        client = dialogflowcx_v3beta1.EntityTypesClient()

    entity_type = dialogflowcx_v3beta1.EntityType(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/entityTypes/{entity_type_id}",
        display_name="updated_size",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_entity_type(
            entity_type=entity_type,
            update_mask=update_mask,
        )
        print(f"Updated entity type: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the entity type and parent agent exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateEntityType request failed for entity type {entity_type_id} in agent {agent_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_entitytypes_entitytype_update]