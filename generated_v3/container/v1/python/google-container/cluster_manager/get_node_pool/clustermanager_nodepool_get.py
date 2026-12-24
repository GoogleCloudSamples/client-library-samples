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

# [START container_v1_clustermanager_nodepool_get]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def get_node_pool(project_id: str, location_id: str, cluster_id: str, node_pool_id: str) -> None:
    """Retrieves details of an existing node pool in a Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID hosting the GKE cluster.
        location_id: The Google Cloud region or zone where the cluster is located.
        cluster_id: The name of the GKE cluster containing the node pool.
        node_pool_id: The identifier of the node pool to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/nodePools/{node_pool_id}"

    try:
        response = client.get_node_pool(name=name)
        print(f"Retrieved node pool: {response.name}")
        print(f"Status: {response.status.name}")
        print(f"Kubernetes version: {response.version}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: node pool not found for project={project_id}, location={location_id}, cluster={cluster_id}, node_pool={node_pool_id}: {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get node pool for project={project_id}, location={location_id}, cluster={cluster_id}, node_pool={node_pool_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_nodepool_get]