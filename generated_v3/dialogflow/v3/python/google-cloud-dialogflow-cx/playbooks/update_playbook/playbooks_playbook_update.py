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

# [START dialogflow_v3_playbooks_playbook_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3.PlaybooksClient()


def update_playbook(
    project_id: str, location_id: str, agent_id: str, playbook_id: str
) -> None:
    """Use the update_playbook method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dialogflow CX location ID.
        agent_id: The ID of the Dialogflow CX agent.
        playbook_id: The ID of the Dialogflow CX playbook to update.
    """
    playbook = dialogflowcx_v3.Playbook(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/playbooks/{playbook_id}",
        display_name="updated_playbook",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    playbooks_client = (
        dialogflowcx_v3.PlaybooksClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
        if location_id != "global"
        else client
    )

    try:
        response = playbooks_client.update_playbook(
            playbook=playbook,
            update_mask=update_mask,
        )
        print(f"Updated playbook: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdatePlaybook request failed for playbook {playbook_id} in agent {agent_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_playbooks_playbook_update]