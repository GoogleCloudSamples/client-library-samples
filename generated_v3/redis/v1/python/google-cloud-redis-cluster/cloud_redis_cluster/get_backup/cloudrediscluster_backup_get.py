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

# [START redis_v1_cloudrediscluster_backup_get]
import sys

import google.api_core.exceptions
from google.cloud import redis_cluster_v1

client = redis_cluster_v1.CloudRedisClusterClient()


def get_backup(
    project_id: str,
    location_id: str,
    backup_collection_id: str,
    backup_id: str,
) -> None:
    """Retrieves details of a specific Redis cluster backup.

    Args:
        project_id: The Google Cloud project ID containing the Redis cluster backup (for example, 'example-project-id').
        location_id: The Google Cloud region where the Redis cluster and backup are located (for example, 'us-central1').
        backup_collection_id: The server-generated ID of the backup collection (for example, retrieved from an existing Redis cluster's backup_collection attribute or ListBackupCollections).
        backup_id: The ID of the backup, either server-generated or caller-specified during backup creation (for example, '20240515123000_1234').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupCollections/{backup_collection_id}/backups/{backup_id}"
    )

    request = redis_cluster_v1.GetBackupRequest(name=name)

    try:
        response = client.get_backup(request=request)
        print(f"Backup name: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Cluster: {response.cluster}")
        print(f"State: {response.state.name}")
        print(f"Total size bytes: {response.total_size_bytes}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get backup {backup_id} in collection {backup_collection_id} "
            f"(project_id={project_id}, location_id={location_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END redis_v1_cloudrediscluster_backup_get]