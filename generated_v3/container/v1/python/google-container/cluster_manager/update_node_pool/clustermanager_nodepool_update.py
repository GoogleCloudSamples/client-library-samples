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

# [START container_v1_clustermanager_nodepool_update]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def update_node_pool(project_id: str, location_id: str, cluster_id: str, node_pool_id: str) -> None:
    """Update a node pool in a Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID hosting the GKE cluster.
        location_id: The Google Cloud zone or region where the cluster resides (for example, 'us-central1-a' or 'us-central1').
        cluster_id: The identifier of the existing GKE cluster hosting the node pool.
        node_pool_id: The identifier of the existing node pool to be updated.
    """
    image_type = "COS_CONTAINERD"
    node_version = "-"
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/nodePools/{node_pool_id}"

    request = container_v1.UpdateNodePoolRequest(
        name=name,
        node_version=node_version,
        image_type=image_type,
    )

    try:
        operation = client.update_node_pool(request=request)
        print(f"Operation name: {operation.name}")
        print(f"Operation status: {operation.status}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update node pool {node_pool_id} in cluster {cluster_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_nodepool_update]