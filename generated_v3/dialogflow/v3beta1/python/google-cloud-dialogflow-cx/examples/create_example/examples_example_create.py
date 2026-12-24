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

# [START dialogflow_v3beta1_examples_example_create]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3beta1


def create_example(
    project_id: str, location_id: str, agent_id: str, playbook_id: str
) -> None:
    """Creates an example for a Dialogflow CX playbook.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
        agent_id: The server-generated ID of the Dialogflow CX agent. Read it from an existing agent (for example, from a list or get response).
        playbook_id: The server-generated ID of the playbook. Read it from an existing playbook (for example, from a list or get response).
    """
    client_options = None
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        client_options = {"api_endpoint": api_endpoint}

    client = dialogflowcx_v3beta1.ExamplesClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"playbooks/{playbook_id}"
    )

    actions = [
        dialogflowcx_v3beta1.Action(
            user_utterance=dialogflowcx_v3beta1.UserUtterance(text="hello")
        ),
        dialogflowcx_v3beta1.Action(
            agent_utterance=dialogflowcx_v3beta1.AgentUtterance(
                text="how can I help you?"
            )
        ),
    ]

    example = dialogflowcx_v3beta1.Example(
        display_name="example-example",
        conversation_state=dialogflowcx_v3beta1.OutputState.OUTPUT_STATE_OK,
        actions=actions,
    )

    request = dialogflowcx_v3beta1.CreateExampleRequest(
        parent=parent,
        example=example,
    )

    try:
        response = client.create_example(request=request)
        print(f"Created example: {response.name}")
    except exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the example does not already exist: {e}",
            file=sys.stderr,
        )
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the playbook exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateExample request failed for playbook {playbook_id} in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_examples_example_create]