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

# [START dialogflow_v3_sessions_fulfill_intent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def fulfill_intent(
    project_id: str,
    location_id: str,
    agent_id: str,
    session_id: str,
    intent_id: str,
) -> None:
    """Fulfills an intent in a conversation session.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID where the agent resides.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        session_id: A caller-chosen unique identifier for the conversation session (up to 36 characters).
        intent_id: The server-generated ID of the matched intent to fulfill.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.SessionsClient(client_options=client_options)

    session_path = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/sessions/{session_id}"
    )
    intent_path = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/intents/{intent_id}"
    )

    match_intent_request = dialogflowcx_v3.MatchIntentRequest(
        session=session_path,
        query_input=dialogflowcx_v3.QueryInput(
            text=dialogflowcx_v3.TextInput(text="hello"),
            language_code="en",
        ),
    )
    match = dialogflowcx_v3.Match(
        intent=dialogflowcx_v3.Intent(name=intent_path),
        match_type=dialogflowcx_v3.Match.MatchType.INTENT,
        confidence=1.0,
    )

    request = dialogflowcx_v3.FulfillIntentRequest(
        match_intent_request=match_intent_request,
        match=match,
    )

    try:
        response = client.fulfill_intent(request=request)
        print(f"Response ID: {response.response_id}")
        for message in response.query_result.response_messages:
            if message.text and message.text.text:
                print(f"Response text: {' '.join(message.text.text)}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: FulfillIntent request failed for session {session_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_sessions_fulfill_intent]