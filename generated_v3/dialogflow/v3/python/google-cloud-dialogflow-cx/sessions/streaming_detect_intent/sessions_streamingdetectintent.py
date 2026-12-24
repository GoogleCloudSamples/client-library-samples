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

# [START dialogflow_v3_sessions_streaming_detect_intent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.SessionsClient()


def streaming_detect_intent(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Use the streaming_detect_intent method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or global location where the agent is hosted.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        session_id: A caller-chosen unique identifier for the session, up to 36 characters (e.g., a random UUID).
    """
    query_input = dialogflowcx_v3.QueryInput(
        text=dialogflowcx_v3.TextInput(text="hello"),
        language_code="en",
    )
    session = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"sessions/{session_id}"
    )

    session_client = (
        dialogflowcx_v3.SessionsClient(
            client_options={
                "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
            }
        )
        if location_id != "global"
        else client
    )

    try:
        requests = [
            dialogflowcx_v3.StreamingDetectIntentRequest(
                session=session,
                query_input=query_input,
            )
        ]
        responses = session_client.streaming_detect_intent(
            requests=iter(requests)
        )

        for response in responses:
            if not response.detect_intent_response:
                continue
            query_result = response.detect_intent_response.query_result
            print(f"Detected intent: {query_result.intent.display_name}")
            texts = [
                " ".join(msg.text.text)
                for msg in query_result.response_messages
                if msg.text
            ]
            print(f"Agent response: {' '.join(texts)}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: StreamingDetectIntent failed for agent {agent_id} in "
            f"location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_sessions_streaming_detect_intent]