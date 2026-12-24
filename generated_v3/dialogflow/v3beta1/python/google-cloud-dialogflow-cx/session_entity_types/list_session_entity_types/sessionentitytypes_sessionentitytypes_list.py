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

# [START dialogflow_v3beta1_sessionentitytypes_sessionentitytypes_list]
import sys

import google.api_core.exceptions
from google.api_core.client_options import ClientOptions
from google.cloud import dialogflowcx_v3beta1


def list_session_entity_types(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Lists session entity types for a Dialogflow CX session.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        session_id: The caller-chosen identifier of the session.
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-dialogflow.googleapis.com")
        if location_id != "global"
        else None
    )
    client = dialogflowcx_v3beta1.SessionEntityTypesClient(
        client_options=client_options
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"sessions/{session_id}"
    )

    request = dialogflowcx_v3beta1.ListSessionEntityTypesRequest(parent=parent)

    try:
        response = client.list_session_entity_types(request=request)
        for session_entity_type in response:
            print(f"Session entity type name: {session_entity_type.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            "Error: Verify that the agent and session exist and that the identifiers are correct: "
            f"{exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListSessionEntityTypes request failed for session {session_id} "
            f"in agent {agent_id}, location {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_sessionentitytypes_sessionentitytypes_list]