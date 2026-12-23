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

# [START dialogflow_v3_tools_toolversion_delete]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.ToolsClient()


def delete_tool_version(
    project_id: str,
    location_id: str,
    agent_id: str,
    tool_id: str,
    version_id: str,
) -> None:
    """Deletes a specific tool version in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Dialogflow CX agent.
        agent_id: The ID of the Dialogflow CX agent.
        tool_id: The ID of the tool.
        version_id: The server-generated ID of the tool version to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"tools/{tool_id}/versions/{version_id}"
    )

    if location_id and location_id != "global":
        api_client = dialogflowcx_v3.ToolsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        api_client = client

    try:
        api_client.delete_tool_version(name=name)
        print(f"Tool version deleted: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the tool version exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteToolVersion request failed for tool version {version_id} "
            f"in tool {tool_id}, agent {agent_id}, project {project_id}, "
            f"location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_tools_toolversion_delete]