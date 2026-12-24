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

# [START alloydb_v1beta_alloydbadmin_backup_delete]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def delete_backup(project_id: str, location_id: str, backup_id: str) -> None:
    """Delete an AlloyDB backup.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the backup is located.
        backup_id: The caller-chosen identifier of the backup to delete.
    """
    name = client.backup_path(project_id, location_id, backup_id)

    try:
        operation = client.delete_backup(name=name)
        # DeleteBackup is a long-running operation; wait for it to complete.
        operation.result()
        print(f"Deleted backup: {name}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to delete backup {backup_id} in project={project_id} location={location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_backup_delete]