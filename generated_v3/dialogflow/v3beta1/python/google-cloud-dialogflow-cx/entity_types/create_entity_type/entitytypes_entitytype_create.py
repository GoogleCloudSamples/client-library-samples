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

# [START dialogflow_v3beta1_entitytypes_entitytype_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def create_entity_type(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates a custom entity type in a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'example-location-id').
        agent_id: The ID of the Dialogflow CX agent (for example, 'example-agent-id').
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.EntityTypesClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    entity_type = dialogflowcx_v3beta1.EntityType(
        display_name="example-entity-type",
        kind=dialogflowcx_v3beta1.EntityType.Kind.KIND_MAP,
        entities=[
            dialogflowcx_v3beta1.EntityType.Entity(
                value="example-value",
                synonyms=["example-value", "example-synonym"],
            )
        ],
    )

    try:
        response = client.create_entity_type(
            parent=parent,
            entity_type=entity_type,
        )
        print(f"Created entity type: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create entity type in project={project_id} location={location_id} agent={agent_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_entitytypes_entitytype_create]