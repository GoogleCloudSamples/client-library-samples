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

# [START ces_v1beta_agentservice_tool_update]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta
from google.protobuf import field_mask_pb2

client = ces_v1beta.AgentServiceClient()


def update_tool(project_id: str, location_id: str, app_id: str, tool_id: str) -> None:
    """Updates an existing Tool resource within a CES App.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID where the CES app is hosted (for example, 'us').
        app_id: The ID of the CES App containing the tool.
        tool_id: The ID of the tool to update.
    """
    tool_name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/tools/{tool_id}"
    )
    tool = ces_v1beta.Tool(
        name=tool_name,
        execution_type=ces_v1beta.ExecutionType.SYNCHRONOUS,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["execution_type"])

    try:
        response = client.update_tool(tool=tool, update_mask=update_mask)
        print(f"Updated tool: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Execution Type: {response.execution_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update tool {tool_id} in app {app_id} "
            f"(project_id={project_id}, location_id={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_tool_update]