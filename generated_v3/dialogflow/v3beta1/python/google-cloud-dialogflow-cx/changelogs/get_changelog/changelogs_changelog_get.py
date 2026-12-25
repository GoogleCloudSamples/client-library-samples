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

# [START dialogflow_v3beta1_changelogs_changelog_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.ChangelogsClient()


def get_changelog(
    project_id: str, location_id: str, agent_id: str, changelog_id: str
) -> None:
    """Retrieves a Dialogflow CX changelog entry.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent.
        changelog_id: The server-generated ID of the changelog to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/changelogs/{changelog_id}"

    # Regional endpoints are required for non-global locations
    changelogs_client = client
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }
        changelogs_client = dialogflowcx_v3beta1.ChangelogsClient(
            client_options=client_options
        )

    request = dialogflowcx_v3beta1.GetChangelogRequest(name=name)

    try:
        response = changelogs_client.get_changelog(request=request)
        print(f"Retrieved changelog: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
        print(f"Action: {response.action}")
        print(f"Resource: {response.resource}")
        print(f"User email: {response.user_email}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: get_changelog failed for project_id={project_id} location_id={location_id} agent_id={agent_id} changelog_id={changelog_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_changelogs_changelog_get]