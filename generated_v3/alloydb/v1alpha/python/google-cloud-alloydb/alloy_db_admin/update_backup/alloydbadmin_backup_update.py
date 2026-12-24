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

# [START alloydb_v1alpha_alloydbadmin_backup_update]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha
from google.protobuf import field_mask_pb2

client = alloydb_v1alpha.AlloyDBAdminClient()


def update_backup(project_id: str, location_id: str, backup_id: str) -> None:
    """Updates an AlloyDB backup.

    Args:
        project_id: The Google Cloud project ID containing the target AlloyDB backup.
        location_id: The Google Cloud region where the AlloyDB backup resides (for example, 'us-central1').
        backup_id: The ID of the AlloyDB backup to update.
    """
    backup_name = f"projects/{project_id}/locations/{location_id}/backups/{backup_id}"
    backup = alloydb_v1alpha.Backup(
        name=backup_name,
        display_name="Updated Backup Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        operation = client.update_backup(backup=backup, update_mask=update_mask)
        response = operation.result()
        print(f"Backup updated successfully: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update AlloyDB backup {backup_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_backup_update]