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

# [START container_v1_clustermanager_set_node_pool_autoscaling]
import sys
import time

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def set_node_pool_autoscaling(
    project_id: str, location_id: str, cluster_id: str, node_pool_id: str
) -> None:
    """Sets the autoscaling configuration for a GKE node pool.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone of the GKE cluster.
        cluster_id: The name of the GKE cluster.
        node_pool_id: The name of the node pool to configure autoscaling for.
    """
    autoscaling = container_v1.NodePoolAutoscaling(
        enabled=True,
        min_node_count=1,
        max_node_count=3,
    )
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/nodePools/{node_pool_id}"

    try:
        request = container_v1.SetNodePoolAutoscalingRequest(
            name=name,
            autoscaling=autoscaling,
        )
        operation = client.set_node_pool_autoscaling(request=request)
        print(f"Initiated autoscaling update operation: {operation.name}")

        operation_name = (
            operation.name
            if operation.name.startswith("projects/")
            else f"projects/{project_id}/locations/{location_id}/operations/{operation.name}"
        )

        while operation.status != container_v1.Operation.Status.DONE:
            time.sleep(5)
            operation = client.get_operation(name=operation_name)

        if operation.error.message:
            raise RuntimeError(f"Operation failed: {operation.error.message}")

        print(f"Node pool autoscaling configured with status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: set_node_pool_autoscaling failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}, node_pool_id={node_pool_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_set_node_pool_autoscaling]