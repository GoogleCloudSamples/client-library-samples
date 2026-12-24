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

# [START dialogflow_v3_tools_tool_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_tool(project_id: str, location_id: str, agent_id: str) -> None:
    """Creates a tool for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or 'global' where the Dialogflow CX
            agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3.ToolsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    tool = dialogflowcx_v3.Tool(
        display_name="example-tool",
        description="Processes example requests.",
        function_spec=dialogflowcx_v3.Tool.FunctionTool(),
    )

    try:
        response = client.create_tool(parent=parent, tool=tool)
        print(f"Created tool: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_tool failed for project_id={project_id}, "
            f"location_id={location_id}, agent_id={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_tools_tool_create]