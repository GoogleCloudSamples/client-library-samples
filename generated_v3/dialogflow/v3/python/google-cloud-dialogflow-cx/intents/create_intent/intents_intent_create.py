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

# [START dialogflow_v3_intents_intent_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.IntentsClient()


def create_intent(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates a Dialogflow CX intent for the specified agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = dialogflowcx_v3.IntentsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    part = dialogflowcx_v3.Intent.TrainingPhrase.Part(text="book a flight to Seattle")
    training_phrase = dialogflowcx_v3.Intent.TrainingPhrase(
        parts=[part],
        repeat_count=1,
    )
    intent = dialogflowcx_v3.Intent(
        display_name="flight-booking",
        description="Demo intent for handling flight booking inquiries.",
        training_phrases=[training_phrase],
    )

    try:
        response = client.create_intent(
            parent=parent,
            intent=intent,
        )
        print(f"Created intent: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the intent display name is unique: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and the parent resource path is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateIntent request failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_intents_intent_create]