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

# [START redis_v1_cloudrediscluster_cluster_create]
import sys

from google.api_core import exceptions
from google.cloud import redis_cluster_v1


def create_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Creates a Redis cluster in the specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the Redis cluster (for example, 'us-central1').
        cluster_id: Caller-chosen unique identifier for the Redis cluster.
    """
    client = redis_cluster_v1.CloudRedisClusterClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = redis_cluster_v1.Cluster(
        shard_count=3,
        node_type=redis_cluster_v1.NodeType.REDIS_SHARED_CORE_NANO,
    )

    try:
        # CreateCluster initiates a long-running operation to provision the cluster
        operation = client.create_cluster(
            parent=parent,
            cluster_id=cluster_id,
            cluster=cluster,
        )
        response = operation.result()
        print(f"Created cluster: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Shard count: {response.shard_count}")
        print(f"State: {response.state.name}")
        print(f"UID: {response.uid}")
    except exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create cluster project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END redis_v1_cloudrediscluster_cluster_create]