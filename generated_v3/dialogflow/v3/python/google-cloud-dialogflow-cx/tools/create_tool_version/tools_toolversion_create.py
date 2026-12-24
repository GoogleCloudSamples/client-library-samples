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

# [START dialogflow_v3_tools_toolversion_create]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_tool_version(
    project_id: str, location_id: str, agent_id: str, tool_id: str
) -> None:
    """Creates a version of a tool in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the agent is located (for example, 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX Agent.
        tool_id: The server-generated ID of the Tool to create a version for.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = ClientOptions(
            api_endpoint=f"{location_id}-dialogflow.googleapis.com"
        )
    client = dialogflowcx_v3.ToolsClient(client_options=client_options)

    snapshot_tool = dialogflowcx_v3.Tool(
        display_name="example-tool",
        description="An example tool",
        tool_type=dialogflowcx_v3.Tool.ToolType.CUSTOMIZED_TOOL,
        function_spec=dialogflowcx_v3.Tool.FunctionTool(
            input_schema={
                "type": "object",
                "properties": {"query": {"type": "string"}},
            },
            output_schema={
                "type": "object",
                "properties": {"result": {"type": "string"}},
            },
        ),
    )
    tool_version = dialogflowcx_v3.ToolVersion(
        display_name="v1.0.0",
        tool=snapshot_tool,
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/tools/{tool_id}"
    )

    try:
        response = client.create_tool_version(
            parent=parent,
            tool_version=tool_version,
        )
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create tool version for project={project_id}, "
            f"location={location_id}, agent={agent_id}, tool={tool_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3_tools_toolversion_create]