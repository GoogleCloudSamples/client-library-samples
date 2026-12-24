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

# [START backupdr_v1_backupdr_backup_update]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1
from google.protobuf import field_mask_pb2

client = backupdr_v1.BackupDRClient()


def update_backup(
    project_id: str,
    location_id: str,
    backup_vault_id: str,
    data_source_id: str,
    backup_id: str,
) -> None:
    """Updates labels for a Backup resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, us-central1).
        backup_vault_id: The ID of the BackupVault.
        data_source_id: The ID of the DataSource.
        backup_id: The ID of the Backup to update.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    backup = backupdr_v1.Backup(
        name=(
            f"projects/{project_id}/locations/{location_id}/"
            f"backupVaults/{backup_vault_id}/dataSources/{data_source_id}/"
            f"backups/{backup_id}"
        ),
        labels={"env": "prod"},
    )

    try:
        operation = client.update_backup(backup=backup, update_mask=update_mask)
        response = operation.result()
        print(f"Updated backup: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateBackup operation failed for backup {backup_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END backupdr_v1_backupdr_backup_update]