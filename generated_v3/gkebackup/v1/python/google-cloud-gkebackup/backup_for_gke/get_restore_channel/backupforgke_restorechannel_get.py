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

# [START gkebackup_v1_backupforgke_restorechannel_get]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def get_restore_channel(
    project_id: str, location_id: str, restore_channel_id: str
) -> None:
    """Retrieves details of a specific RestoreChannel.

    Args:
        project_id: The Google Cloud project ID containing the RestoreChannel
            (for example, 'example-project-id').
        location_id: The Google Cloud region where the RestoreChannel is located
            (for example, 'us-central1').
        restore_channel_id: The identifier of the RestoreChannel (for example,
            'example-restore-channel'). Sourced from an existing RestoreChannel.
    """
    name = f"projects/{project_id}/locations/{location_id}/restoreChannels/{restore_channel_id}"

    request = gke_backup_v1.GetRestoreChannelRequest(name=name)

    try:
        response = client.get_restore_channel(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Destination Project: {response.destination_project}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get RestoreChannel {restore_channel_id} "
            f"in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restorechannel_get]