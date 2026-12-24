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

# [START dialogflow_v3_entitytypes_entitytypes_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def list_entity_types(project_id: str, location_id: str, agent_id: str) -> None:
    """Lists entity types for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID hosting the Dialogflow CX agent
            (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the Dialogflow CX
            agent is located (for example, 'global' or 'us-central1').
        agent_id: The server-generated unique identifier of the Dialogflow CX
            agent (for example, '12345678-abcd-1234-abcd-1234567890ab').
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        entity_types_client = dialogflowcx_v3.EntityTypesClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        entity_types_client = dialogflowcx_v3.EntityTypesClient()

    request = dialogflowcx_v3.ListEntityTypesRequest(
        parent=parent,
    )

    try:
        response = entity_types_client.list_entity_types(request=request)
        for entity_type in response:
            print(f"Entity type display name: {entity_type.display_name}")
            print(f"Entity type resource name: {entity_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list entity types for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_entitytypes_entitytypes_list]