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

# [START monitoring_v3_uptimecheckservice_uptimecheckconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3
from google.protobuf import field_mask_pb2

client = monitoring_v3.UptimeCheckServiceClient()


def update_uptime_check_config(project_id: str, uptime_check_config_id: str) -> None:
    """Updates an existing Uptime check configuration display name.

    Args:
        project_id: The Google Cloud project ID.
        uptime_check_config_id: The server-generated ID of the Uptime check
          config to update. Read from an existing UptimeCheckConfig resource.
    """
    resource_name = (
        f"projects/{project_id}/uptimeCheckConfigs/{uptime_check_config_id}"
    )

    uptime_check_config = monitoring_v3.UptimeCheckConfig(
        name=resource_name,
        display_name="Updated Uptime Check",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])
    request = monitoring_v3.UpdateUptimeCheckConfigRequest(
        uptime_check_config=uptime_check_config,
        update_mask=update_mask,
    )

    try:
        response = client.update_uptime_check_config(request=request)
        print(f"Updated Uptime check config: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update Uptime check config {uptime_check_config_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END monitoring_v3_uptimecheckservice_uptimecheckconfig_update]