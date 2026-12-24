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

# [START dialogflow_v3_sessionentitytypes_sessionentitytypes_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.SessionEntityTypesClient()


def list_session_entity_types(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Lists session entity types for a specific session in a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        session_id: The caller-chosen ID of the session.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/agents/{agent_id}/sessions/{session_id}"
    )

    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id != "global"
        else None
    )
    session_client = dialogflowcx_v3.SessionEntityTypesClient(
        client_options=client_options
    )

    request = dialogflowcx_v3.ListSessionEntityTypesRequest(
        parent=parent,
    )

    try:
        response = session_client.list_session_entity_types(request=request)
        count = 0
        for session_entity_type in response:
            print(f"Session entity type name: {session_entity_type.name}")
            count += 1
        print(f"Total session entity types listed: {count}")
    except google.api_core.exceptions.NotFound as err:
        print(
            f"Error: Check that the agent and session exist and that the IDs are correct: {err}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"Error: ListSessionEntityTypes request failed for session {session_id} "
            f"in agent {agent_id}, location {location_id}, project {project_id}: {err}",
            file=sys.stderr,
        )
# [END dialogflow_v3_sessionentitytypes_sessionentitytypes_list]