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

# [START backupdr_v1_backupdr_datasource_update]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1
from google.protobuf import field_mask_pb2


def update_data_source(
    project_id: str, location_id: str, backup_vault_id: str, data_source_id: str
) -> None:
    """Updates the labels of a BackupDR DataSource.

    Args:
        project_id: The Google Cloud project ID containing the target
            BackupVault and DataSource.
        location_id: The Google Cloud region matching the location of the target
            BackupVault and DataSource.
        backup_vault_id: The identifier of an existing BackupVault under which
            the DataSource resides.
        data_source_id: The server-generated identifier of the DataSource.
    """
    client = backupdr_v1.BackupDRClient()

    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    data_source_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupVaults/{backup_vault_id}/dataSources/{data_source_id}"
    )
    data_source = backupdr_v1.DataSource(
        name=data_source_name,
        labels={"env": "prod"},
    )

    try:
        operation = client.update_data_source(
            update_mask=update_mask,
            data_source=data_source,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: DataSource not found for project_id={project_id}, "
            f"location={location_id}, backup_vault_id={backup_vault_id}, "
            f"data_source_id={data_source_id}: {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update DataSource for project_id={project_id}, "
            f"location={location_id}, backup_vault_id={backup_vault_id}, "
            f"data_source_id={data_source_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1_backupdr_datasource_update]