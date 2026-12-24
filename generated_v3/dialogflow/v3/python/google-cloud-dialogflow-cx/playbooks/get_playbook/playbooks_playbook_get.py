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

# [START dialogflow_v3_playbooks_playbook_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_playbook(
    project_id: str, location_id: str, agent_id: str, playbook_id: str
) -> None:
    """Retrieves the specified playbook from a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is
          located (for example, 'global' or 'us-central1').
        agent_id: The server-generated unique ID of the Dialogflow CX agent.
        playbook_id: The server-generated unique ID of the playbook.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }

    client = dialogflowcx_v3.PlaybooksClient(client_options=client_options)
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/agents/{agent_id}/playbooks/{playbook_id}"
    )

    request = dialogflowcx_v3.GetPlaybookRequest(
        name=name,
    )

    try:
        response = client.get_playbook(request=request)
        print(f"Playbook resource name: {response.name}")
        print(f"Playbook display name: {response.display_name}")
        print(f"Playbook create time: {response.create_time}")
        print(f"Playbook goal: {response.goal}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get playbook (project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}, "
            f"playbook_id={playbook_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3_playbooks_playbook_get]