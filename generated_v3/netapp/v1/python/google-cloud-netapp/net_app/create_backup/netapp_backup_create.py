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

# [START netapp_v1_netapp_backup_create]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def create_backup(
    project_id: str,
    location_id: str,
    backup_vault_id: str,
    backup_id: str,
    volume_id: str,
) -> None:
    """Creates a backup for a Cloud NetApp volume.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        backup_vault_id: The ID of the existing BackupVault (for example, 'example-backup-vault').
        backup_id: The caller-chosen ID to use for the backup (for example, 'example-backup').
        volume_id: The ID of the source Volume to back up (for example, 'example-volume').
    """
    parent = f"projects/{project_id}/locations/{location_id}/backupVaults/{backup_vault_id}"
    backup = netapp_v1.Backup(
        source_volume=f"projects/{project_id}/locations/{location_id}/volumes/{volume_id}"
    )

    try:
        operation = client.create_backup(
            parent=parent,
            backup=backup,
            backup_id=backup_id,
        )
        response = operation.result()
        print(f"Created backup: {response.name}")
        print(f"Creation date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create backup {backup_id} in vault {backup_vault_id} "
            f"for volume {volume_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_backup_create]