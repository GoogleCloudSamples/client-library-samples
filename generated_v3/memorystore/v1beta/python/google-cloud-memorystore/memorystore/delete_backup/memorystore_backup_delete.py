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

# [START memorystore_v1beta_memorystore_backup_delete]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta

client = memorystore_v1beta.MemorystoreClient()


def delete_backup(
    project_id: str,
    location_id: str,
    backup_collection_id: str,
    backup_id: str,
) -> None:
    """Use the delete_backup method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the backup collection and
          backup reside.
        backup_collection_id: The server-generated ID of the backup collection
          containing the backup to delete. Read this from an existing backup
          collection or instance.
        backup_id: The ID of the backup to delete. Read this from an existing
          backup resource, such as from the response of listing backups.
    """
    name = f"projects/{project_id}/locations/{location_id}/backupCollections/{backup_collection_id}/backups/{backup_id}"

    try:
        request = memorystore_v1beta.DeleteBackupRequest(name=name)
        operation = client.delete_backup(request=request)
        operation.result()
        print(f"Deleted backup: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the backup exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteBackup operation failed for backup {backup_id} in collection {backup_collection_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END memorystore_v1beta_memorystore_backup_delete]