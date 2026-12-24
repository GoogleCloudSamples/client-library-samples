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

# [START dialogflow_v3_examples_example_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2


def update_example(
    project_id: str,
    location_id: str,
    agent_id: str,
    playbook_id: str,
    example_id: str,
) -> None:
    """Updates an example in a Dialogflow CX playbook.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID.
        agent_id: The ID of the Dialogflow CX agent. Server-generated; read from an existing agent.
        playbook_id: The ID of the playbook. Server-generated; read from an existing playbook.
        example_id: The ID of the example to update. Server-generated; read from an existing example.
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = dialogflowcx_v3.ExamplesClient(client_options=client_options)

    example = dialogflowcx_v3.Example(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/playbooks/{playbook_id}/examples/{example_id}",
        display_name="updated-example-display-name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_example(
            example=example,
            update_mask=update_mask,
        )
        print(f"Updated example: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateExample request failed for example {example_id} in playbook {playbook_id}, agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_examples_example_update]