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

# [START dialogflow_v3_examples_example_create]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_example(project_id: str, location_id: str, agent_id: str, playbook_id: str) -> None:
    """Create a Dialogflow CX playbook example.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Dialogflow CX agent (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        playbook_id: The server-generated ID of the Dialogflow CX playbook.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = ClientOptions(
            api_endpoint=f"{location_id}-dialogflow.googleapis.com"
        )
    client = dialogflowcx_v3.ExamplesClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/playbooks/{playbook_id}"
    )

    action = dialogflowcx_v3.Action(
        user_utterance=dialogflowcx_v3.UserUtterance(text="Hello")
    )
    example = dialogflowcx_v3.Example(
        display_name="Example Conversation",
        conversation_state=dialogflowcx_v3.OutputState.OUTPUT_STATE_OK,
        actions=[action],
    )

    try:
        response = client.create_example(parent=parent, example=example)
        print(f"Created example: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
        print(f"Conversation state: {response.conversation_state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create example in project={project_id} "
            f"location={location_id} agent={agent_id} playbook={playbook_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_examples_example_create]