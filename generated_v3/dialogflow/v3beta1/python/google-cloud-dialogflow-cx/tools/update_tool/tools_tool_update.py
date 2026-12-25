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

# [START dialogflow_v3beta1_tools_tool_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_tool(project_id: str, location_id: str, agent_id: str, tool_id: str) -> None:
    """Updates an existing tool in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The region or location ID of the Dialogflow CX agent.
        agent_id: The server-generated ID of the Dialogflow CX agent containing the tool.
        tool_id: The server-generated ID of the Tool to update.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3beta1.ToolsClient(client_options=client_options)

    tool_name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/tools/{tool_id}"
    )
    tool = dialogflowcx_v3beta1.Tool(
        name=tool_name,
        display_name="example-updated-tool",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_tool(tool=tool, update_mask=update_mask)
        print(f"Updated tool: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update tool {tool_id} in agent {agent_id} "
            f"(project={project_id}, location={location_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_tools_tool_update]