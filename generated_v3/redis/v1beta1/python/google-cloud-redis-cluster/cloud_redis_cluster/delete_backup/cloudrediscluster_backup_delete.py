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

# [START redis_v1beta1_cloudrediscluster_backup_delete]
import sys

from google.api_core import exceptions
from google.cloud import redis_cluster_v1beta1

client = redis_cluster_v1beta1.CloudRedisClusterClient()


def delete_backup(
    project_id: str, location_id: str, backup_collection_id: str, backup_id: str
) -> None:
    """Deletes an existing Redis Cluster backup.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the backup collection is located.
        backup_collection_id: The server-generated ID of the backup collection.
        backup_id: The ID of the backup to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/backupCollections/{backup_collection_id}/backups/{backup_id}"

    try:
        operation = client.delete_backup(name=name)
        # Wait for the long-running operation to complete
        operation.result()
        print(f"Deleted backup: {name}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteBackup request failed for backup {backup_id} in backup collection {backup_collection_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END redis_v1beta1_cloudrediscluster_backup_delete]