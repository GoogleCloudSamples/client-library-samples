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

# [START dialogflow_v3beta1_tools_restore_tool_version]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def restore_tool_version(
    project_id: str,
    location_id: str,
    agent_id: str,
    tool_id: str,
    version_id: str,
) -> None:
    """Restores a tool version to the draft tool.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent. Obtain this ID from an existing agent (for example, using ListAgents).
        tool_id: The server-generated ID of the Tool. Obtain this ID from an existing tool (for example, using ListTools).
        version_id: The server-generated ID of the tool version to restore. Obtain this ID from an existing tool version (for example, using ListToolVersions).
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/tools/{tool_id}/versions/{version_id}"

    if location_id != "global":
        tools_client = dialogflowcx_v3beta1.ToolsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        tools_client = dialogflowcx_v3beta1.ToolsClient()

    request = dialogflowcx_v3beta1.RestoreToolVersionRequest(name=name)

    try:
        response = tools_client.restore_tool_version(request=request)
        print(f"Tool version restored: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RestoreToolVersion request failed for tool version {version_id} in tool {tool_id}, agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_tools_restore_tool_version]