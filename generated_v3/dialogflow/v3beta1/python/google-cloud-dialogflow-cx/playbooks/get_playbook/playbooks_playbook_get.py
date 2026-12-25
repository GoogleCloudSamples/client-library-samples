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

# [START dialogflow_v3beta1_playbooks_playbook_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def get_playbook(project_id: str, location_id: str, agent_id: str, playbook_id: str) -> None:
    """Retrieves a Dialogflow CX playbook by resource name.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1' or 'global').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, '12345678-1234-1234-1234-1234567890ab').
        playbook_id: The server-generated ID of the playbook to retrieve (for example, '12345678-1234-1234-1234-1234567890ab').
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id and location_id != "global"
        else None
    )
    client = dialogflowcx_v3beta1.PlaybooksClient(client_options=client_options)
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/playbooks/{playbook_id}"

    request = dialogflowcx_v3beta1.GetPlaybookRequest(name=name)

    try:
        response = client.get_playbook(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Goal: {response.goal}")
        print(f"Token Count: {response.token_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get playbook {playbook_id} in agent {agent_id} "
            f"(project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_playbooks_playbook_get]