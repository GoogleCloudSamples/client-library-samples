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

# [START ces_v1_agentservice_changelog_get]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def get_changelog(
    project_id: str, location_id: str, app_id: str, changelog_id: str
) -> None:
    """Retrieve an existing changelog for a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the CES app.
        app_id: The ID of the CES app.
        changelog_id: The server-generated ID of the changelog entry.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/apps/{app_id}/changelogs/{changelog_id}"
    )

    request = ces_v1.GetChangelogRequest(name=name)

    try:
        response = client.get_changelog(request=request)
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get changelog (project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, "
            f"changelog_id={changelog_id}): {err}",
            file=sys.stderr,
        )
        raise

    print(f"Resource ID: {response.name}")
    print(f"Display Name: {response.display_name}")
    print(f"Creation Date: {response.create_time}")
    print(f"Action: {response.action}")
    print(f"Author: {response.author}")
    print(f"Resource Type: {response.resource_type}")


# [END ces_v1_agentservice_changelog_get]