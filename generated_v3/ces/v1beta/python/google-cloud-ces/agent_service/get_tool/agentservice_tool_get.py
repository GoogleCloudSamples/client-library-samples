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

# [START ces_v1beta_agentservice_tool_get]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def get_tool(project_id: str, location_id: str, app_id: str, tool_id: str) -> None:
    """Retrieve a tool from a Customer Engagement Suite (CES) application.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        app_id: The ID of the CES application containing the tool.
        tool_id: The ID of the tool to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/apps/{app_id}/tools/{tool_id}"

    request = ces_v1beta.GetToolRequest(name=name)

    try:
        response = client.get_tool(request=request)
        print(f"Tool retrieved: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get tool (project_id={project_id}, location_id={location_id}, app_id={app_id}, tool_id={tool_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_tool_get]