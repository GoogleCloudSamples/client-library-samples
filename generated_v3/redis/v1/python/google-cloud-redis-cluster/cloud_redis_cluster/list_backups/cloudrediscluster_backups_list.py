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

# [START redis_v1_cloudrediscluster_backups_list]
import sys

import google.api_core.exceptions
from google.cloud import redis_cluster_v1

client = redis_cluster_v1.CloudRedisClusterClient()


def list_backups(project_id: str, location_id: str, backup_collection_id: str) -> None:
    """List backups in a Redis cluster backup collection.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        backup_collection_id: The server-generated ID of the backup collection (for example, 'example-backupcollection-id').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupCollections/{backup_collection_id}"
    )

    request = redis_cluster_v1.ListBackupsRequest(parent=parent)

    try:
        page_result = client.list_backups(request=request)
        for backup in page_result:
            print(f"Backup name: {backup.name}")
            print(f"Cluster: {backup.cluster}")
            print(f"State: {backup.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list backups for project_id={project_id}, "
            f"location_id={location_id}, backup_collection_id={backup_collection_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END redis_v1_cloudrediscluster_backups_list]