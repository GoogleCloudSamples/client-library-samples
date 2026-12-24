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

# [START redis_v1beta1_cloudrediscluster_cluster_delete]
import sys

import google.api_core.exceptions
from google.cloud import redis_cluster_v1beta1

client = redis_cluster_v1beta1.CloudRedisClusterClient()


def delete_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Deletes a Cloud Redis Cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Redis cluster is located (for example, 'us-central1').
        cluster_id: The identifier of the Redis cluster to delete (for example, 'example-cluster').
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        operation = client.delete_cluster(name=name)
        # Wait for the long-running operation to complete.
        operation.result()
        print(f"Deleted cluster: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete Redis cluster '{cluster_id}' in project '{project_id}' and location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END redis_v1beta1_cloudrediscluster_cluster_delete]