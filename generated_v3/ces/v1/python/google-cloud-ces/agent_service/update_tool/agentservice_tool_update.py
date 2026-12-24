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

# [START ces_v1_agentservice_tool_update]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1
from google.protobuf import field_mask_pb2

client = ces_v1.AgentServiceClient()


def update_tool(project_id: str, location_id: str, app_id: str, tool_id: str) -> None:
    """Updates a tool in a Customer Engagement Suite application.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us' or 'eu').
        app_id: The ID of the parent CES application.
        tool_id: The ID of the tool to update.
    """
    tool_name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/tools/{tool_id}"
    )
    tool = ces_v1.Tool(
        name=tool_name,
        execution_type=ces_v1.ExecutionType.SYNCHRONOUS,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["execution_type"])

    request = ces_v1.UpdateToolRequest(
        tool=tool,
        update_mask=update_mask,
    )

    try:
        response = client.update_tool(request=request)
        print(f"Updated tool: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Display Name: {response.display_name}")
        print(f"Execution Type: {response.execution_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update tool {tool_id} in app {app_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_tool_update]