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

# [START dialogflow_v3beta1_playbooks_playbookversions_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.PlaybooksClient()


def list_playbook_versions(
    project_id: str, location_id: str, agent_id: str, playbook_id: str
) -> None:
    """Lists versions of a playbook in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent. Read this from an existing agent.
        playbook_id: The server-generated ID of the playbook. Read this from an existing playbook.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"playbooks/{playbook_id}"
    )

    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        playbooks_client = dialogflowcx_v3beta1.PlaybooksClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        playbooks_client = client

    request = dialogflowcx_v3beta1.ListPlaybookVersionsRequest(
        parent=parent,
    )

    try:
        response = playbooks_client.list_playbook_versions(request=request)
        for version in response:
            print(f"Playbook version name: {version.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the agent and playbook exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Ensure appropriate permissions are granted to access the playbook: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListPlaybookVersions request failed for playbook {playbook_id} "
            f"in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_playbooks_playbookversions_list]