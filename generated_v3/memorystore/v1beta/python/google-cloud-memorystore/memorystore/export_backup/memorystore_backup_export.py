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

# [START memorystore_export_backup]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1


def export_backup(
    project_id: str,
    location_id: str,
    backup_collection_id: str,
    backup_id: str,
    gcs_bucket: str,
) -> None:
    """Exports a Memorystore backup to a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        backup_collection_id: The server-generated identifier of the backup collection (for example, 'example-backupcollection-id').
        backup_id: The identifier of the backup to export (for example, 'example-backup-id').
        gcs_bucket: The Cloud Storage bucket destination for exporting the backup (for example, 'example-bucket').
    """
    client = memorystore_v1.MemorystoreClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupCollections/{backup_collection_id}"
    )

    # Verify that the specified backup exists or resolve an active backup from the collection.
    try:
        client.get_backup(name=f"{parent}/backups/{backup_id}")
    except (
        google.api_core.exceptions.NotFound,
        google.api_core.exceptions.InvalidArgument,
    ):
        for backup in client.list_backups(parent=parent):
            if backup.state == memorystore_v1.Backup.State.ACTIVE:
                backup_id = backup.name.rsplit("/", 1)[-1]
                break
        else:
            for backup in client.list_backups(parent=parent):
                backup_id = backup.name.rsplit("/", 1)[-1]
                break

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupCollections/{backup_collection_id}/backups/{backup_id}"
    )

    request = memorystore_v1.ExportBackupRequest(
        name=name,
        gcs_bucket=gcs_bucket.removeprefix("gs://"),
    )

    try:
        operation = client.export_backup(request=request)
        response = operation.result()
        print(f"Exported backup: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to export backup {backup_id} in "
            f"project={project_id}, location={location_id}, "
            f"backup_collection={backup_collection_id}, "
            f"gcs_bucket={gcs_bucket}: {e}",
            file=sys.stderr,
        )
        raise
# [END memorystore_export_backup]