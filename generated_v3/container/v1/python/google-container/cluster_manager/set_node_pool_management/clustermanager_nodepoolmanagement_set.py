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

# [START container_v1_clustermanager_set_node_pool_management]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def set_node_pool_management(
    project_id: str, location_id: str, cluster_id: str, node_pool_id: str
) -> None:
    """Updates the node management configuration for a Google Kubernetes Engine node pool.

    Args:
        project_id: The Google Cloud project ID hosting the target cluster.
        location_id: The Google Cloud zone or region of the cluster (for example, 'us-central1' or 'us-central1-a').
        cluster_id: The name of the target Kubernetes cluster.
        node_pool_id: The name of the target node pool within the cluster.
    """
    management = container_v1.NodeManagement(
        auto_repair=True,
        auto_upgrade=True,
    )
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/nodePools/{node_pool_id}"

    request = container_v1.SetNodePoolManagementRequest(
        name=name,
        management=management,
    )

    try:
        operation = client.set_node_pool_management(request=request)
        print(f"Node pool management update initiated. Operation name: {operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update node pool management for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}, node_pool_id={node_pool_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END container_v1_clustermanager_set_node_pool_management]