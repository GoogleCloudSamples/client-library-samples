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

# [START dialogflow_v3beta1_sessions_match_intent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def match_intent(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Matches an intent based on conversational query input.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent (for
          example, 'b8303370-13ad-4e44-b045-86f784e12e09'). Read from an
          existing agent.
        session_id: A caller-chosen unique identifier for the session (for
          example, '12345678-abcd-ef01-2345-6789abcdef01'). Maximum 36
          characters.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }
    client = dialogflowcx_v3beta1.SessionsClient(client_options=client_options)

    session = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/sessions/{session_id}"
    )
    query_input = dialogflowcx_v3beta1.QueryInput(
        text=dialogflowcx_v3beta1.TextInput(text="hello"),
        language_code="en",
    )

    request = dialogflowcx_v3beta1.MatchIntentRequest(
        session=session,
        query_input=query_input,
    )

    try:
        response = client.match_intent(request=request)
        for match in response.matches:
            print(f"Matched intent: {match.intent.display_name}")
            print(f"Confidence: {match.confidence}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: match_intent failed for project_id={project_id} "
            f"location_id={location_id} agent_id={agent_id} "
            f"session_id={session_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_sessions_match_intent]