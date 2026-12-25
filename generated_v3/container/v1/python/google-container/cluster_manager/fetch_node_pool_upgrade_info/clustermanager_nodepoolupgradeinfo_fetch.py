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

# [START container_v1_clustermanager_fetch_node_pool_upgrade_info]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def fetch_node_pool_upgrade_info(
    project_id: str, location_id: str, cluster_id: str, node_pool_id: str
) -> None:
    """Fetches upgrade information for a GKE node pool.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone for the cluster (for example, 'us-central1').
        cluster_id: The caller-specified name or ID of the GKE cluster.
        node_pool_id: The caller-specified name or ID of the node pool.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/nodePools/{node_pool_id}"

    try:
        response = client.fetch_node_pool_upgrade_info(name=name)
        print(f"Auto upgrade status: {list(response.auto_upgrade_status)}")
        print(f"Minor target version: {response.minor_target_version}")
        print(f"Patch target version: {response.patch_target_version}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to fetch node pool upgrade info for "
            f"project_id={project_id} location_id={location_id} "
            f"cluster_id={cluster_id} node_pool_id={node_pool_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_fetch_node_pool_upgrade_info]