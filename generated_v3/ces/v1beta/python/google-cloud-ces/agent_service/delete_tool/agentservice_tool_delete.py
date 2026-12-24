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

# [START ces_v1beta_agentservice_tool_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def delete_tool(project_id: str, location_id: str, app_id: str, tool_id: str) -> None:
    """Deletes a tool from an app.

    Args:
        project_id: The Google Cloud project ID to which the app and tool belong.
        location_id: The location where the parent app and tool are provisioned.
        app_id: The identifier of the existing parent app, read from an existing
            App resource.
        tool_id: The identifier of the tool to delete, obtained from an existing
            Tool resource or creation response.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/tools/{tool_id}"
    )

    try:
        client.delete_tool(name=name)
        print(f"Deleted tool: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete tool (project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, tool_id={tool_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END ces_v1beta_agentservice_tool_delete]