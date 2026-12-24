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

# [START dialogflow_v3_playbooks_playbooks_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def list_playbooks(project_id: str, location_id: str, agent_id: str) -> None:
    """Lists playbooks for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the Dialogflow CX agent is hosted.
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    client_options = None
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        client_options = {"api_endpoint": api_endpoint}

    client = dialogflowcx_v3.PlaybooksClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3.ListPlaybooksRequest(parent=parent)

    try:
        response = client.list_playbooks(request=request)
        for playbook in response:
            print(f"Playbook Name: {playbook.name}")
            print(f"Display Name: {playbook.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListPlaybooks request failed for agent {agent_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_playbooks_playbooks_list]