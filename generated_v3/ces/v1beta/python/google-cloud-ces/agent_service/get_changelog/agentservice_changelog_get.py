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

# [START ces_v1beta_agentservice_changelog_get]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def get_changelog(
    project_id: str, location_id: str, app_id: str, changelog_id: str
) -> None:
    """Retrieve details of a specific changelog for a CES app.

    Args:
        project_id: The Google Cloud project ID hosting the CES app.
        location_id: The Google Cloud region or location where the app is deployed.
        app_id: The identifier of the app containing the changelog.
        changelog_id: The server-generated ID of the changelog to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/apps/{app_id}/changelogs/{changelog_id}"

    try:
        response = client.get_changelog(name=name)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Action: {response.action}")
        print(f"Author: {response.author}")
        print(f"Resource Type: {response.resource_type}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get changelog (project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, "
            f"changelog_id={changelog_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_changelog_get]