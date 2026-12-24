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

# [START redis_v1beta1_cloudrediscluster_export_backup]
import sys

import google.api_core.exceptions
from google.cloud import redis_cluster_v1beta1


def export_backup(
    project_id: str,
    location_id: str,
    backup_collection_id: str,
    backup_id: str,
    gcs_bucket: str,
) -> None:
    """Exports a Redis cluster backup to a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        backup_collection_id: Identifier of the BackupCollection (for example,
          'example-backupcollection-id').
        backup_id: Identifier of the Backup (for example, 'example-backup-id').
        gcs_bucket: The destination Cloud Storage bucket name without 'gs://'
          prefix (for example, 'example-export-bucket').
    """
    client = redis_cluster_v1beta1.CloudRedisClusterClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupCollections/{backup_collection_id}/backups/{backup_id}"
    )

    request = redis_cluster_v1beta1.ExportBackupRequest(
        name=name,
        gcs_bucket=gcs_bucket,
    )

    try:
        # ExportBackup is a long-running operation; wait for it to complete.
        operation = client.export_backup(request=request)
        response = operation.result()
        print(f"Exported backup: {response.name}")
        print(f"Creation time: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"Total size bytes: {response.total_size_bytes}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to export backup project_id={project_id} "
            f"location_id={location_id} backup_collection_id={backup_collection_id} "
            f"backup_id={backup_id} gcs_bucket={gcs_bucket}: {e}",
            file=sys.stderr,
        )
        raise
# [END redis_v1beta1_cloudrediscluster_export_backup]