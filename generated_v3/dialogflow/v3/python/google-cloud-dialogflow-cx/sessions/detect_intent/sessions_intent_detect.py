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

# [START dialogflow_v3_sessions_detect_intent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def detect_intent(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Sends a conversational query to a session and detects the user intent.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        agent_id: The ID of the Agent (for example, 'example-agent-id').
        session_id: Unique identifier for the session, chosen by the caller (for
          example, 'example-session-id'). Must not exceed 36 characters.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.SessionsClient(client_options=client_options)

    text_input = dialogflowcx_v3.TextInput(text="Hello")
    query_input = dialogflowcx_v3.QueryInput(text=text_input, language_code="en")
    session = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"sessions/{session_id}"
    )

    request = dialogflowcx_v3.DetectIntentRequest(
        session=session,
        query_input=query_input,
    )

    try:
        response = client.detect_intent(request=request)
        print(f"Detected intent: {response.query_result.intent.display_name}")
        for message in response.query_result.response_messages:
            if message.text and message.text.text:
                print(f"Agent response: {' '.join(message.text.text)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to detect intent for project_id={project_id} "
            f"location_id={location_id} agent_id={agent_id} "
            f"session_id={session_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_sessions_detect_intent]