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

# [START ces_v1_agentservice_toolset_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def delete_toolset(
    project_id: str, location_id: str, app_id: str, toolset_id: str
) -> None:
    """Deletes a toolset from an app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        app_id: The ID of the parent app.
        toolset_id: The ID of the toolset to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/apps/{app_id}/toolsets/{toolset_id}"

    request = ces_v1.DeleteToolsetRequest(
        name=name,
    )

    try:
        client.delete_toolset(request=request)
        print(f"Deleted toolset: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete toolset {toolset_id} in app {app_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_toolset_delete]