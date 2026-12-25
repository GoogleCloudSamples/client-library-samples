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

# [START dialogflow_v3beta1_tools_tool_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.ToolsClient()


def create_tool(project_id: str, location_id: str, agent_id: str) -> None:
    """Create a Dialogflow CX tool in the specified agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent (for example, '00000000-0000-0000-0000-000000000000').
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    tool = dialogflowcx_v3beta1.Tool(
        display_name="example-tool",
        description="Client-side function execution tool",
        function_spec=dialogflowcx_v3beta1.Tool.FunctionTool(),
        tool_type=dialogflowcx_v3beta1.Tool.ToolType.CUSTOMIZED_TOOL,
    )

    tools_client = client
    if location_id != "global":
        tools_client = dialogflowcx_v3beta1.ToolsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )

    request = dialogflowcx_v3beta1.CreateToolRequest(
        parent=parent,
        tool=tool,
    )

    try:
        response = tools_client.create_tool(request=request)
        print(f"Created tool: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create tool in project={project_id} location={location_id} agent={agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_tools_tool_create]