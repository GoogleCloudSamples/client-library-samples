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

# [START agentregistry_v1_agentregistry_mcpservers_search]
import sys

from google.api_core import exceptions
from google.cloud import agentregistry_v1


def search_mcp_servers(project_id: str, location_id: str) -> None:
    """Searches MCP servers within a specified parent resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'global').
    """
    client = agentregistry_v1.AgentRegistryClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = agentregistry_v1.SearchMcpServersRequest(
        parent=parent,
    )

    try:
        response = client.search_mcp_servers(request=request)
        count = 0
        for mcp_server in response:
            count += 1
            print(f"Name: {mcp_server.name}")
            print(f"Display Name: {mcp_server.display_name}")
            print(f"Create Time: {mcp_server.create_time}")
            print(f"MCP Server ID: {mcp_server.mcp_server_id}")
        if count == 0:
            print(f"No MCP servers found in {parent}.")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to search MCP servers in project '{project_id}' location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END agentregistry_v1_agentregistry_mcpservers_search]