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

# [START dialogflow_v3beta1_entitytypes_import_entity_types]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def import_entity_types(project_id: str, location_id: str, agent_id: str) -> None:
    """Imports entity types into a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the agent is located (for example, 'us-central1' or 'global').
        agent_id: Server-generated unique identifier of the Dialogflow CX agent (for example, '12345678-1234-1234-1234-123456789abc').
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3beta1.EntityTypesClient(client_options=client_options)
    merge_option = dialogflowcx_v3beta1.ImportEntityTypesRequest.MergeOption.REPLACE
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    entity_types_content = dialogflowcx_v3beta1.InlineSource(
        content=(
            b'{"entityTypes": [{"displayName": "example-entity-type", '
            b'"kind": "KIND_MAP", '
            b'"entities": [{"value": "example-value", "synonyms": ["example-synonym"]}]}]}'
        )
    )

    request = dialogflowcx_v3beta1.ImportEntityTypesRequest(
        parent=parent,
        entity_types_content=entity_types_content,
        merge_option=merge_option,
    )

    try:
        operation = client.import_entity_types(request=request)
        response = operation.result()
        print(f"Imported entity types: {response.entity_types}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to import entity types for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_entitytypes_import_entity_types]