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

# [START container_v1beta1_clustermanager_nodepool_create]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def create_node_pool(
    project_id: str, location_id: str, cluster_id: str, node_pool_id: str
) -> None:
    """Creates a node pool in a Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone for the cluster.
        cluster_id: The ID of the cluster in which to create the node pool.
        node_pool_id: A caller-chosen unique identifier for the node pool.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    )
    node_pool = container_v1beta1.NodePool(
        name=node_pool_id,
        initial_node_count=1,
        config=container_v1beta1.NodeConfig(
            machine_type="e2-medium",
        ),
    )
    request = container_v1beta1.CreateNodePoolRequest(
        parent=parent,
        node_pool=node_pool,
    )

    try:
        operation = client.create_node_pool(request=request)
        print(f"Node pool creation operation: {operation.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the identifier is not already in use: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the target cluster exists and the resource IDs"
            f" are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateNodePool failed for node pool {node_pool_id} in"
            f" cluster {cluster_id} (project {project_id}, location"
            f" {location_id}): {e}",
            file=sys.stderr,
        )


# [END container_v1beta1_clustermanager_nodepool_create]