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

# [START container_v1beta1_clustermanager_nodepool_get]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def get_node_pool(project_id: str, location_id: str, cluster_id: str, node_pool_id: str) -> None:
    """Retrieves a specific node pool in a Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone for the cluster (for example, 'us-central1' or 'us-central1-a').
        cluster_id: The caller-chosen name of the cluster.
        node_pool_id: The caller-chosen name of the node pool to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/nodePools/{node_pool_id}"
    request = container_v1beta1.GetNodePoolRequest(name=name)

    try:
        response = client.get_node_pool(request=request)
        print(f"Node pool name: {response.name}")
        print(f"Node pool status: {response.status}")
        print(f"Initial node count: {response.initial_node_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get node pool (project_id={project_id}, location_id={location_id}, cluster_id={cluster_id}, node_pool_id={node_pool_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_nodepool_get]