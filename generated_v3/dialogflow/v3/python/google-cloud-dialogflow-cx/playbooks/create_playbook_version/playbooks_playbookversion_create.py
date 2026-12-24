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

# [START dialogflow_v3_playbooks_playbookversion_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.PlaybooksClient()


def create_playbook_version(
    project_id: str, location_id: str, agent_id: str, playbook_id: str
) -> None:
    """Creates a version snapshot of an existing Dialogflow CX playbook.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID where the agent resides.
        agent_id: The unique identifier of the Dialogflow CX agent. Read from an existing agent resource.
        playbook_id: The unique identifier of the playbook. Read from an existing playbook resource.
    """
    playbook_version = dialogflowcx_v3.PlaybookVersion(
        description="Production release snapshot",
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/agents/{agent_id}/playbooks/{playbook_id}"
    )

    playbooks_client = client
    if location_id and location_id != "global":
        playbooks_client = dialogflowcx_v3.PlaybooksClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    request = dialogflowcx_v3.CreatePlaybookVersionRequest(
        parent=parent,
        playbook_version=playbook_version,
    )

    try:
        response = playbooks_client.create_playbook_version(request=request)
        print(f"Created playbook version: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent and playbook exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the playbook version does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreatePlaybookVersion request failed for playbook {playbook_id} "
            f"in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_playbooks_playbookversion_create]