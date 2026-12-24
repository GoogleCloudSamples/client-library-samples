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

# [START ces_v1_agentservice_tool_delete]
import sys

from google.api_core import exceptions
from google.cloud import ces_v1


def delete_tool(project_id: str, location_id: str, app_id: str, tool_id: str) -> None:
    """Deletes a tool from an application.

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The location ID of the CES app.
        app_id: The ID of the CES app.
        tool_id: The ID of the tool to delete.
    """
    client = ces_v1.AgentServiceClient(transport="rest")

    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/tools/{tool_id}"
    )

    request = ces_v1.DeleteToolRequest(name=name)

    try:
        client.delete_tool(request=request)
        print(f"Deleted tool: {name}")
    except exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete tool project_id={project_id} location_id={location_id} app_id={app_id} tool_id={tool_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_tool_delete]