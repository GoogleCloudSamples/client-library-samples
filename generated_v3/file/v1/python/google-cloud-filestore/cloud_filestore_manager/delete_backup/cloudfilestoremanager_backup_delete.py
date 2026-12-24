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

# [START file_v1_cloudfilestoremanager_backup_delete]
import sys

import google.api_core.exceptions
from google.cloud import filestore_v1

client = filestore_v1.CloudFilestoreManagerClient()


def delete_backup(location_id: str, backup_id: str, project_id: str) -> None:
    """Deletes an existing Filestore backup.

    Args:
        location_id: The Google Cloud region where the Filestore backup is located (for example, 'us-central1').
        backup_id: The ID of the Filestore backup to delete.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/backups/{backup_id}"

    request = filestore_v1.DeleteBackupRequest(name=name)

    try:
        # DeleteBackup is a long-running operation.
        operation = client.delete_backup(request=request)
        operation.result()
        print(f"Deleted backup: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete backup {backup_id} in location {location_id} for project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END file_v1_cloudfilestoremanager_backup_delete]