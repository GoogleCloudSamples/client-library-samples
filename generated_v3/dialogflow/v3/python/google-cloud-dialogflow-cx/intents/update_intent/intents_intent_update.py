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

# [START dialogflow_v3_intents_intent_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2


def update_intent(
    project_id: str, location_id: str, agent_id: str, intent_id: str
) -> None:
    """Updates the display name of a Dialogflow CX intent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or multi-region of the agent.
        agent_id: The unique identifier of the Dialogflow CX agent.
        intent_id: The unique identifier of the intent to update.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3.IntentsClient(client_options=client_options)

    intent = dialogflowcx_v3.Intent(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/intents/{intent_id}",
        display_name="updated-demo-intent",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_intent(
            intent=intent,
            update_mask=update_mask,
        )
        print(f"Updated intent: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateIntent request failed for intent {intent_id} in agent {agent_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_intents_intent_update]