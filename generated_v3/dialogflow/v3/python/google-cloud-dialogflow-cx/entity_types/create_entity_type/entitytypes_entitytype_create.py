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

# [START dialogflow_v3_entitytypes_entitytype_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_entity_type(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates an entity type in a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the agent is located (for example, 'global' or 'us-central1').
        agent_id: The server-generated UUID of the Dialogflow CX agent (for example, '11111111-2222-3333-4444-555555555555').
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id and location_id != "global"
        else None
    )
    client = dialogflowcx_v3.EntityTypesClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    entity_type = dialogflowcx_v3.EntityType(
        display_name="size",
        kind=dialogflowcx_v3.EntityType.Kind.KIND_MAP,
        entities=[
            dialogflowcx_v3.EntityType.Entity(
                value="small",
                synonyms=["small", "s", "compact"],
            ),
            dialogflowcx_v3.EntityType.Entity(
                value="medium",
                synonyms=["medium", "m", "regular"],
            ),
            dialogflowcx_v3.EntityType.Entity(
                value="large",
                synonyms=["large", "l", "big"],
            ),
        ],
    )

    try:
        response = client.create_entity_type(
            parent=parent,
            entity_type=entity_type,
        )
        print(f"Created entity type: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Kind: {response.kind.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create entity type in project={project_id!r}, "
            f"location={location_id!r}, agent={agent_id!r}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_entitytypes_entitytype_create]