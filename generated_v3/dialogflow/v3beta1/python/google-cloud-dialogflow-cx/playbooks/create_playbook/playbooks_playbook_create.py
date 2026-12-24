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

# [START dialogflow_v3beta1_playbooks_playbook_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.PlaybooksClient()


def create_playbook(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates a playbook for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    playbook_client = client
    if location_id != "global":
        playbook_client = dialogflowcx_v3beta1.PlaybooksClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    playbook = dialogflowcx_v3beta1.Playbook(
        display_name="customer-service-playbook",
        goal="Help customers troubleshoot product issues and answer FAQs.",
    )

    try:
        response = playbook_client.create_playbook(
            parent=parent,
            playbook=playbook,
        )
        print(f"Created playbook: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent agent exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the resource does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreatePlaybook request failed for agent {agent_id} in location"
            f" {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_playbooks_playbook_create]