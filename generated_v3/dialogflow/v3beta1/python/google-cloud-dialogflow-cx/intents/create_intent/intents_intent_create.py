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

# [START dialogflow_v3beta1_intents_intent_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def create_intent(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates an intent for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.IntentsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    training_phrase = dialogflowcx_v3beta1.Intent.TrainingPhrase(
        parts=[
            dialogflowcx_v3beta1.Intent.TrainingPhrase.Part(
                text="Check order status"
            )
        ],
        repeat_count=1,
    )
    intent = dialogflowcx_v3beta1.Intent(
        display_name="example-order-status",
        description="Handles inquiries regarding order status.",
        training_phrases=[training_phrase],
    )

    try:
        response = client.create_intent(parent=parent, intent=intent)
        print(f"Created intent: {response.name} ({response.display_name})")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the intent display name is unique or update the existing intent: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent agent exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateIntent request failed for agent {agent_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_intents_intent_create]