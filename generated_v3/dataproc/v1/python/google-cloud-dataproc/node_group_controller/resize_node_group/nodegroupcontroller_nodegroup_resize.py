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

# [START dataproc_v1_nodegroupcontroller_resize_node_group]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def resize_node_group(
    project_id: str, region_id: str, cluster_id: str, node_group_id: str
) -> None:
    """Resize a Dataproc node group to a target number of instances.

    Args:
        project_id: The Google Cloud project ID.
        region_id: The Google Cloud region where the Dataproc cluster is located
            (for example, 'us-central1').
        cluster_id: The ID of the Dataproc cluster.
        node_group_id: The ID of the node group to resize.
    """
    client = dataproc_v1.NodeGroupControllerClient(
        client_options={
            "api_endpoint": f"{region_id}-dataproc.googleapis.com:443"
        }
    )
    name = (
        f"projects/{project_id}/regions/{region_id}/clusters/{cluster_id}/"
        f"nodeGroups/{node_group_id}"
    )
    size = 3

    try:
        operation = client.resize_node_group(name=name, size=size)
        response = operation.result()
        print(f"Resized node group: {response.name}")
        print(f"Node group size: {response.node_group_config.num_instances}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to resize node group project_id={project_id} "
            f"region_id={region_id} cluster_id={cluster_id} "
            f"node_group_id={node_group_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_nodegroupcontroller_resize_node_group]