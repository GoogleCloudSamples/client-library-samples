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

# [START dlp_v2_dlpservice_discoveryconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2
from google.protobuf import field_mask_pb2

client = dlp_v2.DlpServiceClient()


def update_discovery_config(
    project_id: str, location_id: str, discovery_config_id: str
) -> None:
    """Updates the display name of a discovery configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location where the discovery configuration is located
            (for example, 'global' or 'us-central1').
        discovery_config_id: The identifier of the discovery configuration to
            update.
    """
    name = f"projects/{project_id}/locations/{location_id}/discoveryConfigs/{discovery_config_id}"
    discovery_config = dlp_v2.DiscoveryConfig(
        display_name="Updated Discovery Config",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        request = dlp_v2.UpdateDiscoveryConfigRequest(
            name=name,
            discovery_config=discovery_config,
            update_mask=update_mask,
        )
        response = client.update_discovery_config(request=request)
        print(f"Updated discovery configuration: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateDiscoveryConfig request failed for discovery configuration {discovery_config_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dlp_v2_dlpservice_discoveryconfig_update]