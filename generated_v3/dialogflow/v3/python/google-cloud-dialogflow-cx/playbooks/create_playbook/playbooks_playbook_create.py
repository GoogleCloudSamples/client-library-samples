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

# [START dialogflow_v3_playbooks_playbook_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_playbook(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates a playbook for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3.PlaybooksClient(client_options=client_options)
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    playbook = dialogflowcx_v3.Playbook(
        display_name="customer-support-playbook",
        goal="Help users resolve inquiries and navigate common account tasks",
    )

    try:
        response = client.create_playbook(
            parent=parent,
            playbook=playbook,
        )
        print(f"Created playbook: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Goal: {response.goal}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create playbook in project={project_id}, "
            f"location={location_id}, agent={agent_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_playbooks_playbook_create]