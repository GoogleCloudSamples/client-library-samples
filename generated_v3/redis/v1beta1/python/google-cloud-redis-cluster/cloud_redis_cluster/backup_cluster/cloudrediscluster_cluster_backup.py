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

# [START redis_v1beta1_cloudrediscluster_backup_cluster]
import sys

import google.api_core.exceptions
from google.cloud import redis_cluster_v1beta1

client = redis_cluster_v1beta1.CloudRedisClusterClient()


def backup_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Creates a backup of a Redis cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        cluster_id: Caller-chosen identifier of the existing Redis cluster to back up (for example, 'example-cluster').
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = redis_cluster_v1beta1.BackupClusterRequest(
        name=name,
    )

    try:
        operation = client.backup_cluster(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")

        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Shard Count: {response.shard_count}")
        print(f"Size GB: {response.size_gb}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to back up cluster {cluster_id} in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END redis_v1beta1_cloudrediscluster_backup_cluster]