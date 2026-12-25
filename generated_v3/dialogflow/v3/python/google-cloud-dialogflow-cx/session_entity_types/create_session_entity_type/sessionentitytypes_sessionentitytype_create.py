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

# [START dialogflow_v3_sessionentitytypes_sessionentitytype_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.SessionEntityTypesClient()


def create_session_entity_type(
    project_id: str,
    location_id: str,
    agent_id: str,
    session_id: str,
    entity_type_id: str,
) -> None:
    """Creates a session entity type for an active Dialogflow CX session.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
        agent_id: The server-generated ID of the existing Dialogflow CX Agent (for example, '12345678-1234-1234-1234-123456789abc').
        session_id: The caller-chosen or runtime session ID (for example, 'example-session-id').
        entity_type_id: The ID of the custom entity type to override or supplement in the session (for example, 'example-entity-type').
    """
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        session_client = dialogflowcx_v3.SessionEntityTypesClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        session_client = client

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"sessions/{session_id}"
    )

    entity = dialogflowcx_v3.EntityType.Entity(
        value="example-value",
        synonyms=["example-value", "example-synonym"],
    )
    session_entity_type = dialogflowcx_v3.SessionEntityType(
        name=(
            f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
            f"sessions/{session_id}/entityTypes/{entity_type_id}"
        ),
        entity_override_mode=(
            dialogflowcx_v3.SessionEntityType.EntityOverrideMode.ENTITY_OVERRIDE_MODE_OVERRIDE
        ),
        entities=[entity],
    )

    try:
        response = session_client.create_session_entity_type(
            parent=parent,
            session_entity_type=session_entity_type,
        )
        print(f"Created session entity type: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create session entity type for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}, session_id={session_id}, "
            f"entity_type_id={entity_type_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_sessionentitytypes_sessionentitytype_create]