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

# [START container_v1beta1_clustermanager_nodepool_update]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def update_node_pool(project_id: str, location_id: str, cluster_id: str, node_pool_id: str) -> None:
    """Updates the version and image type of an existing GKE node pool.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone of the GKE cluster.
        cluster_id: The caller-specified name of the GKE cluster.
        node_pool_id: The caller-specified name of the node pool to update.
    """
    node_version = "-"
    image_type = "COS_CONTAINERD"
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/nodePools/{node_pool_id}"

    request = container_v1beta1.UpdateNodePoolRequest(
        name=name,
        node_version=node_version,
        image_type=image_type,
    )

    try:
        operation = client.update_node_pool(request=request)
        print(f"Node pool update operation initiated: {operation.name}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update node pool {node_pool_id} in cluster {cluster_id} "
            f"(project_id={project_id}, location_id={location_id}): {error.message}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_nodepool_update]