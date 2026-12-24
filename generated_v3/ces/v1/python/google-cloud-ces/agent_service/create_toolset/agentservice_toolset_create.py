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

# [START ces_v1_agentservice_toolset_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def create_toolset(
    project_id: str, location_id: str, app_id: str, toolset_id: str
) -> None:
    """Create a toolset in a CES app using create_toolset.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us' or
          'global').
        app_id: The ID of the parent CES App, sourced from an existing App
          resource.
        toolset_id: The caller-specified ID to assign to the toolset.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    toolset = ces_v1.Toolset(
        display_name="example-toolset",
        mcp_toolset=ces_v1.McpToolset(
            server_address="https://example.com/mcp/",
        ),
    )

    try:
        response = client.create_toolset(
            parent=parent,
            toolset=toolset,
            toolset_id=toolset_id,
        )
        print(f"Created toolset: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create toolset {toolset_id} in projects/{project_id}/locations/{location_id}/apps/{app_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END ces_v1_agentservice_toolset_create]