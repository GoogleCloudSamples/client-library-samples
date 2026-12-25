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

# [START netapp_v1_netapp_quotarule_update]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1
from google.protobuf import field_mask_pb2

client = netapp_v1.NetAppClient()


def update_quota_rule(
    project_id: str, location_id: str, volume_id: str, quota_rule_id: str
) -> None:
    """Updates a Cloud NetApp Volumes quota rule.

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The Cloud NetApp location name (for example, 'us-central1').
        volume_id: The identifier of the NetApp volume containing the quota rule.
        quota_rule_id: The identifier of the quota rule to update. Must contain only letters, numbers, underscore, and hyphen, starting with a letter or underscore, and up to 63 characters.
    """
    quota_rule_name = (
        f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}"
        f"/quotaRules/{quota_rule_id}"
    )

    quota_rule = netapp_v1.QuotaRule(
        name=quota_rule_name,
        description="Updated quota rule description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_quota_rule(
            quota_rule=quota_rule,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated quota rule: {response.name}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to update quota rule {quota_rule_id} "
            f"for volume {volume_id} in {project_id}/{location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_quotarule_update]