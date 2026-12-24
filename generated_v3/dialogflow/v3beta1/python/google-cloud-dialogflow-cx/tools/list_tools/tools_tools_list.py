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

# [START dialogflow_v3beta1_tools_tools_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def list_tools(project_id: str, location_id: str, agent_id: str) -> None:
    """Lists tools in a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent resides (for example, 'us-central1').
        agent_id: The ID of the Dialogflow CX agent. Read this from an existing agent.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.ToolsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3beta1.ListToolsRequest(
        parent=parent,
    )

    try:
        response = client.list_tools(request=request)
        for tool in response:
            print(f"Tool name: {tool.name}")
            print(f"Tool display name: {tool.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the agent exists and that the project ID, location, and agent ID are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: Failed to list tools for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_tools_tools_list]