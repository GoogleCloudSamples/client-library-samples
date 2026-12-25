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

# [START dataproc_v1_nodegroupcontroller_nodegroup_get]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def get_node_group(
    project_id: str, region_id: str, cluster_id: str, node_group_id: str
) -> None:
    """Retrieves a Dataproc node group.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        region_id: The Google Cloud region where the Dataproc cluster and node group reside (for example, 'us-central1').
        cluster_id: The ID or name of the Dataproc cluster hosting the node group (for example, 'example-cluster-id').
        node_group_id: The caller-chosen or server-assigned ID of the Dataproc node group (for example, 'example-nodegroup-id').
    """
    client_options = {"api_endpoint": f"{region_id}-dataproc.googleapis.com"}
    client = dataproc_v1.NodeGroupControllerClient(client_options=client_options)

    name = f"projects/{project_id}/regions/{region_id}/clusters/{cluster_id}/nodeGroups/{node_group_id}"

    request = dataproc_v1.GetNodeGroupRequest(name=name)

    try:
        response = client.get_node_group(request=request)
        print(f"Node group retrieved: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get node group {node_group_id} in cluster {cluster_id} "
            f"region {region_id} project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_nodegroupcontroller_nodegroup_get]