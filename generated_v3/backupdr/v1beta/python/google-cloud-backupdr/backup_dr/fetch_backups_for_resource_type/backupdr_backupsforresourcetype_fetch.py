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

# [START backupdr_v1beta_backupdr_fetch_backups_for_resource_type]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta

client = backupdr_v1beta.BackupDRClient()


def fetch_backups_for_resource_type(
    project_id: str,
    location_id: str,
    backup_vault_id: str,
    data_source_id: str,
) -> None:
    """Fetches backups associated with a specific resource type.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the BackupVault and DataSource are located.
        backup_vault_id: The identifier of the BackupVault.
        data_source_id: The server-generated ID of the DataSource.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupVaults/{backup_vault_id}/dataSources/{data_source_id}"
    )
    resource_type = "compute.googleapis.com/Instance"

    request = backupdr_v1beta.FetchBackupsForResourceTypeRequest(
        parent=parent,
        resource_type=resource_type,
    )

    try:
        response = client.fetch_backups_for_resource_type(request=request)
        print(f"Backups for resource type '{resource_type}':")
        for backup in response:
            print(f"- Backup name: {backup.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the DataSource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: FetchBackupsForResourceType failed for data source {data_source_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END backupdr_v1beta_backupdr_fetch_backups_for_resource_type]