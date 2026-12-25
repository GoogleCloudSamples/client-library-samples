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

# [START dialogflow_v3_sessions_server_streaming_detect_intent]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3


def server_streaming_detect_intent(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Performs server-streaming intent detection on a conversation session.

    Args:
        project_id: Google Cloud project ID.
        location_id: Google Cloud region or location of the Dialogflow CX agent
            (for example, 'global' or 'us-central1').
        agent_id: ID of the Dialogflow CX agent.
        session_id: Unique identifier for the conversation session (up to 36
            characters, for example, 'test-session-123').
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3.SessionsClient(client_options=client_options)

    session = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/sessions/{session_id}"
    query_input = dialogflowcx_v3.QueryInput(
        text=dialogflowcx_v3.TextInput(text="Hello"),
        language_code="en-US",
    )

    request = dialogflowcx_v3.DetectIntentRequest(
        session=session,
        query_input=query_input,
    )

    try:
        response_stream = client.server_streaming_detect_intent(request=request)
        for response in response_stream:
            print(f"Response ID: {response.response_id}")
            for message in response.query_result.response_messages:
                if message.text:
                    print(f"Agent response: {' '.join(message.text.text)}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: ServerStreamingDetectIntent request failed for session {session_id} in agent {agent_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_sessions_server_streaming_detect_intent]