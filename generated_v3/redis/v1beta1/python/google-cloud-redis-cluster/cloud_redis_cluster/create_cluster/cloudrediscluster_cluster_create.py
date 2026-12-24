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

# [START redis_v1beta1_cloudrediscluster_cluster_create]
import sys

import google.api_core.exceptions
from google.cloud import redis_cluster_v1beta1


def create_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Creates a Redis cluster in the specified Google Cloud region.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Redis cluster is located (for example, 'us-central1').
        cluster_id: Caller-chosen ID of the Cluster (for example, 'example-cluster'). Must be 1 to 63 characters, start with a letter, end with a letter or number, and contain only lowercase letters, numbers, and hyphens.
    """
    client = redis_cluster_v1beta1.CloudRedisClusterClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = redis_cluster_v1beta1.Cluster(
        node_type=redis_cluster_v1beta1.NodeType.REDIS_SHARED_CORE_NANO,
        shard_count=3,
        psc_configs=[
            redis_cluster_v1beta1.PscConfig(
                network=f"projects/{project_id}/global/networks/default"
            )
        ],
    )

    try:
        # CreateCluster initiates a long-running operation on the regional cluster resource.
        operation = client.create_cluster(
            parent=parent,
            cluster_id=cluster_id,
            cluster=cluster,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Node Type: {response.node_type.name}")
        print(f"Shard Count: {response.shard_count}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create Redis cluster {cluster_id!r} in project {project_id!r}, location {location_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END redis_v1beta1_cloudrediscluster_cluster_create]