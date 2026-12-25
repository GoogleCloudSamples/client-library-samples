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

# [START netapp_v1_netapp_quotarule_get]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def get_quota_rule(
    project_id: str, location_id: str, volume_id: str, quota_rule_id: str
) -> None:
    """Retrieve a NetApp volume quota rule by ID.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the volume.
        volume_id: The ID of the NetApp volume.
        quota_rule_id: The ID of the quota rule to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}/quotaRules/{quota_rule_id}"

    request = netapp_v1.GetQuotaRuleRequest(name=name)

    try:
        response = client.get_quota_rule(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Disk limit (MiB): {response.disk_limit_mib}")
        print(f"Target: {response.target}")
        print(f"Type: {response.type_.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get quota rule '{quota_rule_id}' for volume '{volume_id}' in location '{location_id}' and project '{project_id}': {e}",
            file=sys.stderr,
        )
        raise


# [END netapp_v1_netapp_quotarule_get]