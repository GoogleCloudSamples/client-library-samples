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

# [START backupdr_v1_backupdr_datasource_get]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1


def get_data_source(
    project_id: str,
    location_id: str,
    backup_vault_id: str,
    data_source_id: str,
) -> None:
    """Retrieve details of a Backup and DR data source.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        backup_vault_id: The ID of the BackupVault enclosing the data source.
        data_source_id: The server-generated ID of the DataSource.
    """
    client = backupdr_v1.BackupDRClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/backupVaults/"
        f"{backup_vault_id}/dataSources/{data_source_id}"
    )

    request = backupdr_v1.GetDataSourceRequest(name=name)

    try:
        response = client.get_data_source(request=request)
        print(f"Resource ID: {response.name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(f"Backup Count: {response.backup_count}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.NotFound:
        print(
            f"error: data source not found for project_id={project_id} "
            f"location_id={location_id} backup_vault_id={backup_vault_id} "
            f"data_source_id={data_source_id}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get data source for project_id={project_id} "
            f"location_id={location_id} backup_vault_id={backup_vault_id} "
            f"data_source_id={data_source_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1_backupdr_datasource_get]