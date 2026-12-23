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

# [START memorystore_v1_memorystore_backup_delete]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1

client = memorystore_v1.MemorystoreClient()


def delete_backup(
    project_id: str,
    location_id: str,
    backup_collection_id: str,
    backup_id: str,
) -> None:
    """Use the delete_backup method to delete an existing backup.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        backup_collection_id: The ID of the backup collection. This ID is server-generated when backups are created for an instance; obtain it from an existing instance or from a ListBackupCollections response.
        backup_id: The ID of the backup to delete. This ID is server-generated (for example, '20250101120000_example') or user-specified at creation; obtain it from a ListBackups response or existing backup resource.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupCollections/{backup_collection_id}/backups/{backup_id}"
    )

    request = memorystore_v1.DeleteBackupRequest(name=name)

    try:
        # DeleteBackup is a long-running operation; wait for it to finish.
        operation = client.delete_backup(request=request)
        operation.result()
        print(f"Deleted backup: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete backup (project_id={project_id}, "
            f"location_id={location_id}, backup_collection_id={backup_collection_id}, "
            f"backup_id={backup_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1_memorystore_backup_delete]