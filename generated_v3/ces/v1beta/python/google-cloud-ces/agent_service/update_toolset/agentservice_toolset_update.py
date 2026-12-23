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

# [START ces_v1beta_agentservice_toolset_update]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta
from google.protobuf import field_mask_pb2

client = ces_v1beta.AgentServiceClient()


def update_toolset(project_id: str, location_id: str, app_id: str, toolset_id: str) -> None:
    """Update a CES toolset's description.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        app_id: The ID of the CES app containing the toolset.
        toolset_id: The ID of the toolset to update.
    """
    toolset = ces_v1beta.Toolset(
        name=f"projects/{project_id}/locations/{location_id}/apps/{app_id}/toolsets/{toolset_id}",
        description="Updated toolset description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_toolset(
            toolset=toolset,
            update_mask=update_mask,
        )
        print(f"Updated toolset: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update toolset {toolset_id} in app {app_id} "
            f"(project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_toolset_update]