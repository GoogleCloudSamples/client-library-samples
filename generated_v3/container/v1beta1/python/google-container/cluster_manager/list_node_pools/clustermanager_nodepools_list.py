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

# [START container_v1beta1_clustermanager_nodepools_list]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def list_node_pools(project_id: str, location_id: str, cluster_id: str) -> None:
    """Lists node pools in a Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID hosting the GKE cluster.
        location_id: The Google Cloud location (region or zone) in which the
          cluster resides (for example, 'us-central1' or 'us-central1-a').
        cluster_id: The name of the target cluster whose node pools are listed.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    request = container_v1beta1.ListNodePoolsRequest(parent=parent)

    try:
        response = client.list_node_pools(request=request)
        for node_pool in response.node_pools:
            print(f"Node pool name: {node_pool.name}")
            print(f"Status: {node_pool.status.name}")
            print(f"Initial node count: {node_pool.initial_node_count}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list node pools for project={project_id} location={location_id} cluster={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_nodepools_list]