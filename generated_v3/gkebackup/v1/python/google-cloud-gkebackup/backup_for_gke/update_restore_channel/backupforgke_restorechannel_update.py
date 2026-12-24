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

# [START gkebackup_v1_backupforgke_restorechannel_update]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1
from google.protobuf import field_mask_pb2

client = gke_backup_v1.BackupForGKEClient()


def update_restore_channel(
    project_id: str, location_id: str, restore_channel_id: str
) -> None:
    """Updates a RestoreChannel description in Backup for GKE.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the RestoreChannel is located.
        restore_channel_id: The ID of the existing RestoreChannel to update.
    """
    restore_channel = gke_backup_v1.RestoreChannel(
        name=f"projects/{project_id}/locations/{location_id}/restoreChannels/{restore_channel_id}",
        description="Updated description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_restore_channel(
            restore_channel=restore_channel,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated restore channel: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update restore channel {restore_channel_id} in projects/{project_id}/locations/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restorechannel_update]