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

# [START netapp_v1_netapp_quotarule_create]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def create_quota_rule(
    quota_rule_id: str, project_id: str, location_id: str, volume_id: str
) -> None:
    """Create a NetApp quota rule on an existing volume.

    Args:
        quota_rule_id: The caller-chosen ID to assign to the new QuotaRule. Must
          contain only letters, numbers, underscores, and hyphens, starting with
          a letter or underscore, ending with a letter, underscore, or number,
          with a maximum length of 63 characters.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the parent volume.
        volume_id: The ID of the parent NetApp volume on which to create the
          quota rule.
    """
    parent = f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}"
    quota_rule = netapp_v1.QuotaRule(
        type_=netapp_v1.QuotaRule.Type.DEFAULT_USER_QUOTA,
        disk_limit_mib=100,
    )

    try:
        operation = client.create_quota_rule(
            parent=parent,
            quota_rule_id=quota_rule_id,
            quota_rule=quota_rule,
        )
        response = operation.result()
        print(f"Created quota rule: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Disk limit (MiB): {response.disk_limit_mib}")
        print(f"State: {response.state.name}")
        print(f"Type: {response.type_.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create quota rule {quota_rule_id} in project={project_id} location={location_id} volume={volume_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_quotarule_create]