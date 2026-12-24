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

# [START ces_v1beta_toolservice_retrieve_tool_schema]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.ToolServiceClient()


def retrieve_tool_schema(
    project_id: str, location_id: str, app_id: str, tool_id: str
) -> None:
    """Retrieves the schema for a tool in an app.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id')
        location_id: The Google Cloud region where the service is located (for
          example, 'us')
        app_id: ID of the App (for example, 'example-app-id')
        tool_id: The ID of the tool to retrieve the schema for.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    tool = f"projects/{project_id}/locations/{location_id}/apps/{app_id}/tools/{tool_id}"

    request = ces_v1beta.RetrieveToolSchemaRequest(
        parent=parent,
        tool=tool,
    )

    try:
        response = client.retrieve_tool_schema(request=request)
        print(f"Tool: {response.tool}")
        print(f"Input Schema: {response.input_schema}")
        print(f"Output Schema: {response.output_schema}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: retrieve_tool_schema failed for project_id={project_id} "
            f"location_id={location_id} app_id={app_id} tool_id={tool_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END ces_v1beta_toolservice_retrieve_tool_schema]