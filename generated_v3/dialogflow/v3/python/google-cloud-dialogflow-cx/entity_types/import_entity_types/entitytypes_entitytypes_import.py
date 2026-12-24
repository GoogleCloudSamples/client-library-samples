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

# [START dialogflow_v3_entitytypes_import_entity_types]
import sys

from google.api_core.exceptions import GoogleAPICallError, NotFound
from google.cloud import dialogflowcx_v3


def import_entity_types(project_id: str, location_id: str, agent_id: str) -> None:
    """Imports entity types into a Dialogflow CX agent.

    Args:
        project_id: Specify the project ID where the Dialogflow CX agent is hosted.
        location_id: Specify the Google Cloud region where the Dialogflow CX agent is located.
        agent_id: Provide the unique ID of an existing Dialogflow CX agent.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.EntityTypesClient(client_options=client_options)

    merge_option = dialogflowcx_v3.ImportEntityTypesRequest.MergeOption.MERGE
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    entity_types_content = dialogflowcx_v3.InlineSource(
        content=(
            b'{"entityTypes": [{"displayName": "example-entity-type",'
            b' "kind": "KIND_MAP",'
            b' "entities": [{"value": "example-value",'
            b' "synonyms": ["example-value"]}]}]}'
        )
    )

    request = dialogflowcx_v3.ImportEntityTypesRequest(
        parent=parent,
        entity_types_content=entity_types_content,
        merge_option=merge_option,
    )

    try:
        operation = client.import_entity_types(request=request)
        response = operation.result()
        print(f"Imported entity types: {response.entity_types}")
    except NotFound as e:
        print(
            f"Error: Check that the agent exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except GoogleAPICallError as e:
        print(
            f"Error: ImportEntityTypes operation failed for agent {agent_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_entitytypes_import_entity_types]