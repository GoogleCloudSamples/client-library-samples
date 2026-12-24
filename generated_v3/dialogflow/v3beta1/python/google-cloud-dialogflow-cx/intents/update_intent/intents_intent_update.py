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

# [START dialogflow_v3beta1_intents_intent_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_intent(
    project_id: str, location_id: str, agent_id: str, intent_id: str
) -> None:
    """Updates the display name of an existing Dialogflow CX intent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        intent_id: The server-generated ID of the intent to update.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3beta1.IntentsClient(client_options=client_options)

    intent = dialogflowcx_v3beta1.Intent(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/intents/{intent_id}",
        display_name="example-updated-display-name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_intent(
            intent=intent,
            update_mask=update_mask,
        )
        print(f"Intent ID: {response.name.split('/')[-1]}")
        print(f"Display Name: {response.display_name}")
        print(f"Name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update intent {intent_id} in agent {agent_id} "
            f"(project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_intents_intent_update]