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

# [START dlp_v2_dlpservice_discoveryconfig_delete]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2

client = dlp_v2.DlpServiceClient()


def delete_discovery_config(
    project_id: str, location_id: str, discovery_config_id: str
) -> None:
    """Deletes a discovery configuration in Sensitive Data Protection.

    Args:
        project_id: The Google Cloud project ID that owns the discovery configuration.
        location_id: The geographic location where the discovery configuration is stored.
        discovery_config_id: The identifier of the discovery configuration to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/discoveryConfigs/{discovery_config_id}"

    try:
        client.delete_discovery_config(name=name)
        print(f"Deleted discovery configuration: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: Discovery configuration not found: project_id={project_id}, location_id={location_id}, discovery_config_id={discovery_config_id}: {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to delete discovery configuration: project_id={project_id}, location_id={location_id}, discovery_config_id={discovery_config_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dlp_v2_dlpservice_discoveryconfig_delete]