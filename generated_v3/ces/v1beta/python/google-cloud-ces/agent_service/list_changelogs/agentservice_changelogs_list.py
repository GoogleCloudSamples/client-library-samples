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

# [START ces_v1beta_agentservice_changelogs_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def list_changelogs(project_id: str, location_id: str, app_id: str) -> None:
    """Lists changelogs for an app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us').
        app_id: The identifier of the App whose changelogs are listed.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1beta.ListChangelogsRequest(
        parent=parent,
    )

    try:
        response = client.list_changelogs(request=request)
        for changelog in response:
            print(
                f"Changelog: {changelog.name}, "
                f"Action: {changelog.action}, "
                f"Create Time: {changelog.create_time}, "
                f"Display Name: {changelog.display_name}, "
                f"Resource Type: {changelog.resource_type}"
            )
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: list_changelogs failed for project_id={project_id} "
            f"location_id={location_id} app_id={app_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_changelogs_list]