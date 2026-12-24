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

# [START container_v1beta1_clustermanager_set_node_pool_size]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1


def set_node_pool_size(
    project_id: str,
    location_id: str,
    cluster_id: str,
    node_pool_id: str,
    node_count: int,
) -> None:
    """Sets the node pool size for a Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone for the cluster.
        cluster_id: The name of the cluster.
        node_pool_id: The name of the node pool to resize.
        node_count: The desired node count for the pool.
    """
    client = container_v1beta1.ClusterManagerClient()
    node_pool_path = (
        f"projects/{project_id}/locations/{location_id}/"
        f"clusters/{cluster_id}/nodePools/{node_pool_id}"
    )

    request = container_v1beta1.SetNodePoolSizeRequest(
        name=node_pool_path,
        node_count=int(node_count),
    )

    try:
        operation = client.set_node_pool_size(request=request)
        print(f"Node pool resize operation initiated: {operation.name}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to set node pool size for project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id} "
            f"node_pool_id={node_pool_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_set_node_pool_size]