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

# [START dialogflow_v3beta1_tools_toolversion_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def create_tool_version(
    project_id: str, location_id: str, agent_id: str, tool_id: str
) -> None:
    """Creates a version snapshot of a Dialogflow CX tool.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located
          (for example, 'us-central1' or 'global').
        agent_id: The ID of the Dialogflow CX agent.
        tool_id: The ID of the Dialogflow CX tool to version.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3beta1.ToolsClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/tools/{tool_id}"
    )
    tool_version = dialogflowcx_v3beta1.ToolVersion(
        display_name="v1",
        tool=dialogflowcx_v3beta1.Tool(
            display_name="example-tool",
            description="Example tool version snapshot.",
            function_spec=dialogflowcx_v3beta1.Tool.FunctionTool(),
        ),
    )

    request = dialogflowcx_v3beta1.CreateToolVersionRequest(
        parent=parent,
        tool_version=tool_version,
    )

    try:
        response = client.create_tool_version(request=request)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create tool version for project={project_id}, "
            f"location={location_id}, agent={agent_id}, tool={tool_id}: {error}",
            file=sys.stderr,
        )
        raise

    print(f"Created tool version: {response.name}")
    print(f"Creation Date: {response.create_time}")
    print(f"Display Name: {response.display_name}")
# [END dialogflow_v3beta1_tools_toolversion_create]