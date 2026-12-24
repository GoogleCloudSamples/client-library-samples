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

# [START ces_v1_toolservice_execute_tool]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1


def execute_tool(
    project_id: str, location_id: str, app_id: str, tool_id: str
) -> None:
    """Executes a CES tool.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud location where the service is located (for
            example, 'us').
        app_id: ID of the App (for example, 'example-app-id').
        tool_id: The ID of the tool to execute (for example, 'example-tool-id').
    """
    client = ces_v1.ToolServiceClient(transport="rest")

    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    tool = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/tools/{tool_id}"
    )

    request = ces_v1.ExecuteToolRequest(
        parent=parent,
        tool=tool,
    )

    try:
        response = client.execute_tool(request=request)
        print(f"Executed Tool: {response.tool}")
        print(f"Response: {dict(response.response)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to execute tool {tool_id} in app {app_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_toolservice_execute_tool]