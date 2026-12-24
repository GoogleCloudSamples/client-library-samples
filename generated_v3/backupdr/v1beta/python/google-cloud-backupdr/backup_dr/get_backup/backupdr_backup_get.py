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

# [START backupdr_v1beta_backupdr_backup_get]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta

client = backupdr_v1beta.BackupDRClient()


def get_backup(
    project_id: str,
    location_id: str,
    backup_vault_id: str,
    data_source_id: str,
    backup_id: str,
) -> None:
    """Retrieve details of a Backup resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Backup and DR resources reside.
        backup_vault_id: The caller-chosen ID of the BackupVault.
        data_source_id: The server-generated ID of the DataSource.
        backup_id: The server-generated ID of the Backup.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupVaults/{backup_vault_id}/dataSources/{data_source_id}/"
        f"backups/{backup_id}"
    )

    request = backupdr_v1beta.GetBackupRequest(name=name)

    try:
        response = client.get_backup(request=request)
        print(f"Retrieved backup: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetBackup request failed for backup {backup_id} in data source "
            f"{data_source_id}, vault {backup_vault_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END backupdr_v1beta_backupdr_backup_get]