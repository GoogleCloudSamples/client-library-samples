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

# [START dialogflow_v3beta1_sessionentitytypes_sessionentitytype_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def create_session_entity_type(
    project_id: str,
    location_id: str,
    agent_id: str,
    session_id: str,
    entity_type_id: str,
) -> None:
    """Creates a session entity type in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the agent (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent.
        session_id: The caller-chosen unique identifier for the session.
        entity_type_id: The unique identifier of the custom entity type to override or supplement in the session.
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/sessions/{session_id}"
    session_entity_type = dialogflowcx_v3beta1.SessionEntityType(
        name=f"{parent}/entityTypes/{entity_type_id}",
        entity_override_mode=(
            dialogflowcx_v3beta1.SessionEntityType.EntityOverrideMode.ENTITY_OVERRIDE_MODE_OVERRIDE
        ),
        entities=[
            dialogflowcx_v3beta1.EntityType.Entity(
                value="example-value",
                synonyms=["example-value", "example-alternative-value"],
            )
        ],
    )

    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        client = dialogflowcx_v3beta1.SessionEntityTypesClient(
            client_options=client_options
        )
    else:
        client = dialogflowcx_v3beta1.SessionEntityTypesClient()

    try:
        response = client.create_session_entity_type(
            parent=parent,
            session_entity_type=session_entity_type,
        )
        print(f"Created session entity type: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the session entity type does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the project, location, agent, and session identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateSessionEntityType failed for session entity type {entity_type_id} in session {session_id}, agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_sessionentitytypes_sessionentitytype_create]