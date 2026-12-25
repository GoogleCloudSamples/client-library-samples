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

# [START ces_v1_agentservice_toolsets_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def list_toolsets(project_id: str, location_id: str, app_id: str) -> None:
    """Lists toolsets for a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location (for example, 'us').
        app_id: The unique identifier of the app to list toolsets from.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    try:
        response = client.list_toolsets(parent=parent)
        for toolset in response:
            print(f"Toolset name: {toolset.name}")
            if toolset.display_name:
                print(f"Display name: {toolset.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list toolsets for project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_toolsets_list]