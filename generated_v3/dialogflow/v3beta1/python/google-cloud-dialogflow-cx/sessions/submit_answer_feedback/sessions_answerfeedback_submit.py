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

# [START dialogflow_v3beta1_sessions_submit_answer_feedback]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def submit_answer_feedback(
    response_id: str,
    project_id: str,
    location_id: str,
    agent_id: str,
    session_id: str,
) -> None:
    """Submits feedback on a response in a Dialogflow CX session.

    Args:
        response_id: The server-generated ID of the response to update feedback for.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID where the agent is hosted.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        session_id: The caller-chosen or server-tracked identifier of the session.
    """
    client_options = None
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }

    # Answer feedback requires interaction logging and feedback reporting enabled
    agents_client = dialogflowcx_v3beta1.AgentsClient(client_options=client_options)
    agent_name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    )

    try:
        agent = agents_client.get_agent(
            request=dialogflowcx_v3beta1.GetAgentRequest(name=agent_name)
        )
        needs_logging = (
            not agent.advanced_settings.logging_settings.enable_interaction_logging
        )
        needs_feedback = (
            not agent.answer_feedback_settings.enable_answer_feedback
        )

        if needs_logging or needs_feedback:
            agent.advanced_settings.logging_settings.enable_interaction_logging = (
                True
            )
            agent.answer_feedback_settings.enable_answer_feedback = True
            agents_client.update_agent(
                request=dialogflowcx_v3beta1.UpdateAgentRequest(
                    agent=agent,
                    update_mask=field_mask_pb2.FieldMask(
                        paths=[
                            "advanced_settings.logging_settings.enable_interaction_logging",
                            "answer_feedback_settings.enable_answer_feedback",
                        ]
                    ),
                )
            )

        sessions_client = dialogflowcx_v3beta1.SessionsClient(
            client_options=client_options
        )

        session = (
            f"projects/{project_id}/locations/{location_id}"
            f"/agents/{agent_id}/sessions/{session_id}"
        )
        answer_feedback = dialogflowcx_v3beta1.AnswerFeedback(
            rating=dialogflowcx_v3beta1.AnswerFeedback.Rating.THUMBS_UP
        )
        update_mask = field_mask_pb2.FieldMask(paths=["rating"])

        request = dialogflowcx_v3beta1.SubmitAnswerFeedbackRequest(
            session=session,
            response_id=response_id,
            answer_feedback=answer_feedback,
            update_mask=update_mask,
        )

        response = sessions_client.submit_answer_feedback(request=request)
        print(f"Submitted answer feedback for response: {response_id}")
        print(f"Feedback rating: {response.rating}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the session and response exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SubmitAnswerFeedback request failed for session {session_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_sessions_submit_answer_feedback]