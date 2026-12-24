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

# [START ces_v1beta_agentservice_tool_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta


def create_tool(project_id: str, location_id: str, app_id: str, tool_id: str) -> None:
    """Creates a tool in an application.

    Args:
        project_id: The Google Cloud project ID hosting the CES app.
        location_id: The location where the CES app is deployed.
        app_id: The ID of an existing CES application.
        tool_id: The unique identifier for the tool.
    """
    client = ces_v1beta.AgentServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    tool = ces_v1beta.Tool(
        client_function=ces_v1beta.ClientFunction(
            name="example-client-function",
            description="Executes a client-side action.",
        )
    )

    try:
        response = client.create_tool(
            parent=parent,
            tool=tool,
            tool_id=tool_id,
        )
        print(f"Created tool: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create tool in project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, tool_id={tool_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_tool_create]