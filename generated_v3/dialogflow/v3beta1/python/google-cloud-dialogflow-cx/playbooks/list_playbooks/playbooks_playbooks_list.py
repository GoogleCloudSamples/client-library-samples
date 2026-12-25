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

# [START dialogflow_v3beta1_playbooks_playbooks_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.PlaybooksClient()


def list_playbooks(project_id: str, location_id: str, agent_id: str) -> None:
    """Use the list_playbooks method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent. This is server-generated; obtain it from an existing agent.
    """
    global client
    # Regional endpoints are required for locations other than global
    if location_id != "global":
        client = dialogflowcx_v3beta1.PlaybooksClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3beta1.ListPlaybooksRequest(
        parent=parent,
    )

    try:
        response = client.list_playbooks(request=request)
        for playbook in response:
            print(f"Playbook: {playbook.name}")
            print(f"Display name: {playbook.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list playbooks for project_id={project_id} "
            f"location_id={location_id} agent_id={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_playbooks_playbooks_list]