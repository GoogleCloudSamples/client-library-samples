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

# [START dialogflow_v3beta1_sessionentitytypes_sessionentitytype_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3beta1.SessionEntityTypesClient()


def update_session_entity_type(
    project_id: str,
    location_id: str,
    agent_id: str,
    session_id: str,
    entity_type_id: str,
) -> None:
    """Updates a session entity type in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the agent is located.
        agent_id: The unique identifier of the Dialogflow CX agent.
        session_id: The unique identifier of the session.
        entity_type_id: The unique identifier of the session entity type.
    """
    session_client = (
        dialogflowcx_v3beta1.SessionEntityTypesClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
        if location_id != "global"
        else client
    )

    entity_type_name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"sessions/{session_id}/entityTypes/{entity_type_id}"
    )

    session_entity_type = dialogflowcx_v3beta1.SessionEntityType(
        name=entity_type_name,
        entity_override_mode=(
            dialogflowcx_v3beta1.SessionEntityType.EntityOverrideMode.ENTITY_OVERRIDE_MODE_OVERRIDE
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["entity_override_mode"])

    request = dialogflowcx_v3beta1.UpdateSessionEntityTypeRequest(
        session_entity_type=session_entity_type,
        update_mask=update_mask,
    )

    try:
        response = session_client.update_session_entity_type(request=request)
        print(f"Updated session entity type: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the session or agent exists and the identifiers are correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateSessionEntityType request failed for session entity type {entity_type_id} "
            f"in session {session_id} for agent {agent_id} in location {location_id} "
            f"and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_sessionentitytypes_sessionentitytype_update]