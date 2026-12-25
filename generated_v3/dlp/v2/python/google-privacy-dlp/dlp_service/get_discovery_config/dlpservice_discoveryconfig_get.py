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

# [START dlp_v2_dlpservice_discoveryconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2

client = dlp_v2.DlpServiceClient()


def get_discovery_config(
    project_id: str, location_id: str, discovery_config_id: str
) -> None:
    """Retrieves a Cloud DLP discovery configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location (region or 'global') where the discovery config is located.
        discovery_config_id: The ID of the discovery config to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/discoveryConfigs/{discovery_config_id}"

    request = dlp_v2.GetDiscoveryConfigRequest(name=name)

    try:
        response = client.get_discovery_config(request=request)
        print(f"Retrieved discovery config: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Status: {response.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get discovery config {discovery_config_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END dlp_v2_dlpservice_discoveryconfig_get]