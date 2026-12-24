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

# [START backupdr_v1beta_backupdr_backups_list]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta


def list_backups(
    project_id: str, location_id: str, backup_vault_id: str, data_source_id: str
) -> None:
    """Lists backups for a specified data source.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the backup vault and data source are located.
        backup_vault_id: The caller-chosen ID of the backup vault.
        data_source_id: The server-generated ID of the data source.
    """
    client = backupdr_v1beta.BackupDRClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupVaults/{backup_vault_id}/dataSources/{data_source_id}"
    )

    request = backupdr_v1beta.ListBackupsRequest(parent=parent)

    try:
        page_result = client.list_backups(request=request)
        backup_count = 0
        for backup in page_result:
            print(f"Backup: {backup.name}")
            backup_count += 1
        if backup_count == 0:
            print("No backups found.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListBackups request failed for data source {data_source_id} "
            f"in backup vault {backup_vault_id}, location {location_id}, "
            f"project {project_id}: {e}",
            file=sys.stderr,
        )
# [END backupdr_v1beta_backupdr_backups_list]