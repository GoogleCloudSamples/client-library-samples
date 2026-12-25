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

# [START dialogflow_v3beta1_sessions_detect_intent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def detect_intent(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Detects intent from user input in a conversation session.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is hosted (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent. Read this from an existing agent.
        session_id: The caller-chosen unique identifier for the conversation session, up to 36 characters (for example, 'test-session-123').
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.SessionsClient(client_options=client_options)

    session = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/sessions/{session_id}"
    query_input = dialogflowcx_v3beta1.QueryInput(
        text=dialogflowcx_v3beta1.TextInput(text="hello"),
        language_code="en",
    )

    request = dialogflowcx_v3beta1.DetectIntentRequest(
        session=session,
        query_input=query_input,
    )

    try:
        response = client.detect_intent(request=request)
        print(f"Response ID: {response.response_id}")
        for message in response.query_result.response_messages:
            if message.text:
                print(f"Agent response: {' '.join(message.text.text)}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent and session resources exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DetectIntent request failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_sessions_detect_intent]