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

# [START backupdr_v1_backupdr_fetch_backups_for_resource_type]
import sys

from google.api_core import exceptions
from google.cloud import backupdr_v1


def fetch_backups_for_resource_type(
    project_id: str, backup_vault_id: str, location_id: str, datasource_id: str
) -> None:
    """Fetches backups for a specific resource type within a DataSource.

    Args:
        project_id: The Google Cloud project ID where the BackupDR resources reside.
        backup_vault_id: The ID of an existing BackupVault.
        location_id: The Google Cloud region corresponding to the location of
          the BackupVault and DataSource (for example, 'us-central1').
        datasource_id: The server-generated ID of the DataSource.
    """
    client = backupdr_v1.BackupDRClient()

    resource_type = "compute.googleapis.com/Instance"
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupVaults/{backup_vault_id}/dataSources/{datasource_id}"
    )

    request = backupdr_v1.FetchBackupsForResourceTypeRequest(
        parent=parent,
        resource_type=resource_type,
    )

    try:
        response = client.fetch_backups_for_resource_type(request=request)
        backup_count = 0
        for backup in response:
            backup_count += 1
            print(f"Backup resource: {backup.name}")
        print(
            f"Fetched {backup_count} backups for resource type "
            f"{resource_type} in {parent}."
        )
    except exceptions.NotFound as exc:
        print(
            f"error: DataSource not found (project_id={project_id}, "
            f"location_id={location_id}, backup_vault_id={backup_vault_id}, "
            f"datasource_id={datasource_id}): {exc}",
            file=sys.stderr,
        )
        raise
    except exceptions.PermissionDenied as exc:
        print(
            f"error: Permission denied for parent resource (project_id={project_id}, "
            f"location_id={location_id}, backup_vault_id={backup_vault_id}, "
            f"datasource_id={datasource_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1_backupdr_fetch_backups_for_resource_type]