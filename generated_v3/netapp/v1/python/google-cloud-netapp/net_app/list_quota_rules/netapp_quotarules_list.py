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

# [START netapp_v1_netapp_quotarules_list]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def list_quota_rules(project_id: str, location_id: str, volume_id: str) -> None:
    """Lists quota rules for a NetApp volume.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region.
        volume_id: The ID of the NetApp volume.
    """
    parent = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}"
    request = netapp_v1.ListQuotaRulesRequest(parent=parent)

    try:
        response = client.list_quota_rules(request=request)
        for quota_rule in response:
            print(f"Quota Rule: {quota_rule.name}")
            print(f"Create Time: {quota_rule.create_time}")
            print(f"Disk Limit (MiB): {quota_rule.disk_limit_mib}")
            print(f"State: {quota_rule.state.name}")
            print(f"Target: {quota_rule.target}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list quota rules for project={project_id}, "
            f"location={location_id}, volume={volume_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_quotarules_list]