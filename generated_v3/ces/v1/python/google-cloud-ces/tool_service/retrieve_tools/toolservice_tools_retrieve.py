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

# [START ces_v1_toolservice_retrieve_tools]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1


def retrieve_tools(
    project_id: str, location_id: str, app_id: str, toolset_id: str
) -> None:
    """Retrieve tools from a CES toolset.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the CES app is deployed (for example, 'us').
        app_id: The identifier of the CES app (for example, 'example-app-id').
        toolset_id: The identifier of the CES toolset (for example, 'example-toolset-id').
    """
    client = ces_v1.ToolServiceClient()
    toolset = (
        f"projects/{project_id}/locations/{location_id}"
        f"/apps/{app_id}/toolsets/{toolset_id}"
    )

    request = ces_v1.RetrieveToolsRequest(toolset=toolset)

    try:
        response = client.retrieve_tools(request=request)
        print(f"Retrieved {len(response.tools)} tool(s) from toolset {toolset_id}.")
        for tool in response.tools:
            print(f"Tool ID: {tool.name}")
            if tool.display_name:
                print(f"Display Name: {tool.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve tools for project_id={project_id} "
            f"location_id={location_id} app_id={app_id} toolset_id={toolset_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_toolservice_retrieve_tools]