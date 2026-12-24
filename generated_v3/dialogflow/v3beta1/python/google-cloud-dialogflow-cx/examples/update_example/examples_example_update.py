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

# [START dialogflow_v3beta1_examples_example_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_example(
    project_id: str,
    location_id: str,
    agent_id: str,
    playbook_id: str,
    example_id: str,
) -> None:
    """Updates an existing playbook example in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region/location ID where the agent resides.
        agent_id: The ID of the Dialogflow CX agent.
        playbook_id: The ID of the playbook containing the example.
        example_id: The ID of the playbook example to update.
    """
    api_endpoint = (
        "dialogflow.googleapis.com"
        if location_id == "global"
        else f"{location_id}-dialogflow.googleapis.com"
    )
    client = dialogflowcx_v3beta1.ExamplesClient(
        client_options={"api_endpoint": api_endpoint}
    )

    example = dialogflowcx_v3beta1.Example(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/playbooks/{playbook_id}/examples/{example_id}",
        display_name="Updated Example Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_example(
            example=example,
            update_mask=update_mask,
        )
        print(f"Updated example: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_example failed for project_id={project_id} "
            f"location_id={location_id} agent_id={agent_id} "
            f"playbook_id={playbook_id} example_id={example_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_examples_example_update]