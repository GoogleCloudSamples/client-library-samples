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

# [START alloydb_v1beta_alloydbadmin_backup_update]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta
from google.protobuf import field_mask_pb2

client = alloydb_v1beta.AlloyDBAdminClient()


def update_backup(project_id: str, location_id: str, backup_id: str) -> None:
    """Updates an AlloyDB backup.

    Args:
        project_id: The Google Cloud project ID where the AlloyDB backup is located.
        location_id: The Google Cloud region where the AlloyDB backup resides (for example, 'us-central1').
        backup_id: The identifier of the AlloyDB backup to update.
    """
    backup = alloydb_v1beta.Backup(
        name=f"projects/{project_id}/locations/{location_id}/backups/{backup_id}",
        description="Updated backup description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_backup(
            backup=backup,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated backup: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update backup '{backup_id}' in project '{project_id}' "
            f"and location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_backup_update]