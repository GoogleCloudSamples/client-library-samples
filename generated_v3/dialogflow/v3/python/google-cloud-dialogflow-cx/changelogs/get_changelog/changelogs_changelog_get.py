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

# [START dialogflow_v3_changelogs_changelog_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_changelog(
    project_id: str, location_id: str, agent_id: str, changelog_id: str
) -> None:
    """Retrieves a specific changelog for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the Dialogflow CX agent is hosted.
        agent_id: The unique identifier of the Dialogflow CX agent.
        changelog_id: The server-generated unique identifier of the changelog.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/changelogs/{changelog_id}"
    )

    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3.ChangelogsClient(client_options=client_options)

    try:
        response = client.get_changelog(name=name)
        print(f"Retrieved changelog: {response.name}")
        print(f"Action: {response.action}")
        print(f"Resource display name: {response.display_name}")
        print(f"User email: {response.user_email}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetChangelog request failed for changelog {changelog_id} "
            f"under agent {agent_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_changelogs_changelog_get]