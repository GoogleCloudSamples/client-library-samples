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

# [START dialogflow_v3beta1_changelogs_changelogs_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def list_changelogs(project_id: str, location_id: str, agent_id: str) -> None:
    """List changelogs for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX Agent (for example, 'example-agent-id').
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.ChangelogsClient(client_options=client_options)
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3beta1.ListChangelogsRequest(
        parent=parent,
    )

    try:
        response = client.list_changelogs(request=request)
        for changelog in response:
            print(f"Changelog name: {changelog.name}")
            print(f"Display name: {changelog.display_name}")
            print(f"Create time: {changelog.create_time}")
            print(f"Action: {changelog.action}")
            print(f"Resource: {changelog.resource}")
            print(f"Type: {changelog.type_}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list changelogs for project={project_id} location={location_id} agent={agent_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_changelogs_changelogs_list]