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

# [START dialogflow_v3beta1_examples_example_get]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3beta1


def get_example(
    project_id: str,
    location_id: str,
    agent_id: str,
    playbook_id: str,
    example_id: str,
) -> None:
    """Retrieves an existing playbook example from Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID that hosts the Dialogflow CX resources.
        location_id: The location ID matching the region of the Dialogflow CX agent.
        agent_id: The server-generated ID of an existing Dialogflow CX agent.
        playbook_id: The server-generated ID of an existing playbook within the specified agent.
        example_id: The server-generated ID of the playbook example to retrieve.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.ExamplesClient(client_options=client_options)

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"playbooks/{playbook_id}/examples/{example_id}"
    )

    request = dialogflowcx_v3beta1.GetExampleRequest(
        name=name,
    )

    try:
        response = client.get_example(request=request)
        print(f"Retrieved example: {response.name}")
        print(f"Display name: {response.display_name}")
    except exceptions.NotFound as e:
        print(
            "Error: Check that the resource exists and the ID is correct: " f"{e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetExample request failed for example {example_id} in playbook "
            f"{playbook_id}, agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_examples_example_get]