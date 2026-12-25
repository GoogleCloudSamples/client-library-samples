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

# [START dialogflow_v3_playbooks_playbookversion_delete]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3


def delete_playbook_version(
    project_id: str,
    location_id: str,
    agent_id: str,
    playbook_id: str,
    version_id: str,
) -> None:
    """Deletes a specific version of a Dialogflow CX playbook.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Dialogflow CX
          agent.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        playbook_id: The server-generated ID of the playbook.
        version_id: The server-generated ID of the playbook version to delete.
    """
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        client = dialogflowcx_v3.PlaybooksClient(client_options=client_options)
    else:
        client = dialogflowcx_v3.PlaybooksClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"playbooks/{playbook_id}/versions/{version_id}"
    )

    request = dialogflowcx_v3.DeletePlaybookVersionRequest(
        name=name,
    )

    try:
        client.delete_playbook_version(request=request)
        print(f"Deleted playbook version: {name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the playbook version exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeletePlaybookVersion request failed for playbook version"
            f" {version_id} in playbook {playbook_id}, agent {agent_id},"
            f" location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_playbooks_playbookversion_delete]