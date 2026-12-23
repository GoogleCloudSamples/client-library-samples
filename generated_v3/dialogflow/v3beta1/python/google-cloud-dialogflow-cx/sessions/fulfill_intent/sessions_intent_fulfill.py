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

# [START dialogflow_v3beta1_sessions_fulfill_intent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.SessionsClient()


def fulfill_intent(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Use the fulfill_intent method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        session_id: A caller-chosen unique identifier for the conversation session, up to 36 characters (such as a UUID).
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    session_client = dialogflowcx_v3beta1.SessionsClient(client_options=client_options)

    session_path = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"sessions/{session_id}"
    )

    # Prepare match intent request to identify matched intent for the query
    match_intent_request = dialogflowcx_v3beta1.MatchIntentRequest(
        session=session_path,
        query_input=dialogflowcx_v3beta1.QueryInput(
            text=dialogflowcx_v3beta1.TextInput(text="hello"),
            language_code="en",
        ),
    )

    try:
        match_response = session_client.match_intent(request=match_intent_request)
        match = match_response.matches[0]

        fulfill_intent_request = dialogflowcx_v3beta1.FulfillIntentRequest(
            match_intent_request=match_intent_request,
            match=match,
        )

        response = session_client.fulfill_intent(request=fulfill_intent_request)

        print(f"Response ID: {response.response_id}")
        for message in response.query_result.response_messages:
            if message.text:
                print(f"Response text: {' '.join(message.text.text)}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: FulfillIntent request failed for session {session_id} in "
            f"agent {agent_id} (project {project_id}, location {location_id}): {exc}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_sessions_fulfill_intent]