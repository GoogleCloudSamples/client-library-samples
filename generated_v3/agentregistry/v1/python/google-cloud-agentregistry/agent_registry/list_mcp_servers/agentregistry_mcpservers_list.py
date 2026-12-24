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

# [START agentregistry_v1_agentregistry_mcpservers_list]
import sys

import google.api_core.exceptions
from google.cloud import agentregistry_v1


def list_mcp_servers(project_id: str, location_id: str) -> None:
    """Lists MCP servers in a specified Google Cloud project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for
          example, 'global').
    """
    client = agentregistry_v1.AgentRegistryClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = agentregistry_v1.ListMcpServersRequest(parent=parent)
        response = client.list_mcp_servers(request=request)

        for mcp_server in response:
            print(
                f"Creation Date: {mcp_server.create_time}, "
                f"Display Name: {mcp_server.display_name}, "
                f"MCP Server ID: {mcp_server.mcp_server_id}, "
                f"Name: {mcp_server.name}"
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list MCP servers in project={project_id!r} location={location_id!r}: {e}",
            file=sys.stderr,
        )
        raise
# [END agentregistry_v1_agentregistry_mcpservers_list]