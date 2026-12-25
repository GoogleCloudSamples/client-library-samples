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

# [START dialogflow_v3_entitytypes_export_entity_types]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def export_entity_types(
    project_id: str, location_id: str, agent_id: str, entity_type_id: str
) -> None:
    """Exports specified entity types to inline content.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Agent (for example, 'example-agent-id').
        entity_type_id: The server-generated ID of the EntityType to export (for example, 'example-entitytype-id').
    """
    api_endpoint = (
        f"{location_id}-dialogflow.googleapis.com"
        if location_id != "global"
        else "dialogflow.googleapis.com"
    )
    client = dialogflowcx_v3.EntityTypesClient(
        client_options={"api_endpoint": api_endpoint}
    )

    entity_types = [
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/entityTypes/{entity_type_id}"
    ]
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    entity_types_content_inline = True

    request = dialogflowcx_v3.ExportEntityTypesRequest(
        parent=parent,
        entity_types=entity_types,
        entity_types_content_inline=entity_types_content_inline,
    )

    try:
        # ExportEntityTypes returns a long-running operation
        operation = client.export_entity_types(request=request)
        response = operation.result()
        print(f"Exported entity types: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to export entity types for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}, "
            f"entity_type_id={entity_type_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_entitytypes_export_entity_types]