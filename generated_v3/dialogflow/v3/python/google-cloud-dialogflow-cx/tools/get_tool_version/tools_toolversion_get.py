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

# [START dialogflow_v3_tools_toolversion_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_tool_version(
    project_id: str,
    location_id: str,
    agent_id: str,
    tool_id: str,
    version_id: str,
) -> None:
    """Retrieves a specific version of a Dialogflow CX tool.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the agent is hosted (for
          example, 'us-central1').
        agent_id: The ID of the Dialogflow CX agent (for example, 'example-agent-id').
        tool_id: The ID of the tool (for example, 'example-tool-id').
        version_id: The ID of the tool version (for example, 'example-version-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/tools/{tool_id}/versions/{version_id}"

    # Regional endpoints are required for locations outside 'global'.
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        tools_client = dialogflowcx_v3.ToolsClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        tools_client = dialogflowcx_v3.ToolsClient()

    request = dialogflowcx_v3.GetToolVersionRequest(
        name=name,
    )

    try:
        response = tools_client.get_tool_version(request=request)
        print(f"Retrieved tool version: {response.name}")
        print(f"Display name: {response.display_name}")
        if response.create_time:
            print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve tool version for project={project_id}, "
            f"location={location_id}, agent={agent_id}, tool={tool_id}, "
            f"version={version_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3_tools_toolversion_get]