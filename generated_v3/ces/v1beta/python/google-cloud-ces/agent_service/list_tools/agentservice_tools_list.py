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

# [START ces_v1beta_agentservice_tools_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def list_tools(project_id: str, location_id: str, app_id: str) -> None:
    """Lists tools defined within an app.

    Args:
        project_id: The Google Cloud project ID hosting the CES app.
        location_id: The Google Cloud region where the CES app resides.
        app_id: The ID of an existing CES app whose tools are listed.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1beta.ListToolsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_tools(request=request)
        for tool in page_result:
            print(f"Tool name: {tool.name}")
            print(f"Tool display name: {tool.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: list_tools failed for project_id={project_id} "
            f"location_id={location_id} app_id={app_id}: {e.message}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_tools_list]