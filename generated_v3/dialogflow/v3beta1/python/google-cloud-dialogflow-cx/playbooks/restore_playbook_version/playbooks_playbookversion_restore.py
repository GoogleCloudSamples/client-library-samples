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

# [START dialogflow_v3beta1_playbooks_restore_playbook_version]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def restore_playbook_version(
    project_id: str,
    location_id: str,
    agent_id: str,
    playbook_id: str,
    version_id: str,
) -> None:
    """Restores a specified playbook version.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        agent_id: ID of the Agent (for example, 'example-agent-id')
        playbook_id: ID of the Playbook (for example, 'example-playbook-id')
        version_id: ID of the Version (for example, 'example-version-id')
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.PlaybooksClient(client_options=client_options)

    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"playbooks/{playbook_id}/versions/{version_id}"
    )

    request = dialogflowcx_v3beta1.RestorePlaybookVersionRequest(
        name=name,
    )

    try:
        response = client.restore_playbook_version(request=request)
        playbook = response.playbook
        print(f"Restored playbook: {playbook.name}")
        print(f"Display name: {playbook.display_name}")
        if playbook.create_time:
            print(f"Creation date: {playbook.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to restore playbook version {version_id} for playbook {playbook_id} "
            f"in agent {agent_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3beta1_playbooks_restore_playbook_version]