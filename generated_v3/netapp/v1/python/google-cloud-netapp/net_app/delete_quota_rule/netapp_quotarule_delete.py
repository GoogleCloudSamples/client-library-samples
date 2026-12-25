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

# [START netapp_v1_netapp_quotarule_delete]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def delete_quota_rule(
    project_id: str, location_id: str, volume_id: str, quota_rule_id: str
) -> None:
    """Delete a NetApp quota rule from a volume.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the NetApp volume.
        volume_id: The ID of the NetApp volume containing the quota rule.
        quota_rule_id: The ID of the quota rule to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/volumes/{volume_id}/quotaRules/{quota_rule_id}"
    )

    try:
        operation = client.delete_quota_rule(name=name)
        operation.result()
        print(f"Deleted quota rule: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete quota rule {quota_rule_id} in volume {volume_id} ({project_id}/{location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_quotarule_delete]