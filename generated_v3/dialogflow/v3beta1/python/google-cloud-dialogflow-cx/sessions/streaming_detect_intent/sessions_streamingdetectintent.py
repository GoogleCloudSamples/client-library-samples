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

# [START dialogflow_v3beta1_sessions_streaming_detect_intent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.SessionsClient()


def streaming_detect_intent(
    project_id: str, location_id: str, agent_id: str, session_id: str
) -> None:
    """Use the streaming_detect_intent method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID (for example, 'global' or 'us-central1').
        agent_id: The ID of the Dialogflow CX agent.
        session_id: A caller-chosen unique identifier for the session, up to 36 characters.
    """
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        session_client = dialogflowcx_v3beta1.SessionsClient(
            client_options=client_options
        )
    else:
        session_client = client

    audio_config = dialogflowcx_v3beta1.InputAudioConfig(
        audio_encoding=dialogflowcx_v3beta1.AudioEncoding.AUDIO_ENCODING_LINEAR_16,
        sample_rate_hertz=16000,
    )
    query_input = dialogflowcx_v3beta1.QueryInput(
        language_code="en",
        audio=dialogflowcx_v3beta1.AudioInput(config=audio_config),
    )
    session = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/sessions/{session_id}"

    def request_generator():
        # The initial request specifies the session and audio configuration
        yield dialogflowcx_v3beta1.StreamingDetectIntentRequest(
            session=session,
            query_input=query_input,
        )

    try:
        responses = session_client.streaming_detect_intent(
            requests=request_generator()
        )
        for response in responses:
            if response.recognition_result:
                print(f"Transcript: {response.recognition_result.transcript}")
            if response.detect_intent_response:
                print(f"Response ID: {response.detect_intent_response.response_id}")
                query_result = response.detect_intent_response.query_result
                if query_result.intent:
                    print(f"Detected intent: {query_result.intent.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check that the input configuration and session path format are valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: StreamingDetectIntent failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_sessions_streaming_detect_intent]