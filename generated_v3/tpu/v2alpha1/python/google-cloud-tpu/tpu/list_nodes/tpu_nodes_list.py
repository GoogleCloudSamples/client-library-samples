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

# [START tpu_v2alpha1_tpu_nodes_list]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2alpha1

client = tpu_v2alpha1.TpuClient()


def list_nodes(project_id: str, location_id: str) -> None:
    """Lists Cloud TPU nodes in a specific location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone for Cloud TPU nodes (for example, 'us-central1-a').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = tpu_v2alpha1.ListNodesRequest(parent=parent)
        page_result = client.list_nodes(request=request)

        node_count = 0
        for node in page_result:
            node_count += 1
            print(f"Node name: {node.name}")
            print(f"State: {node.state}")
            print(f"Accelerator type: {node.accelerator_type}")
        print(f"Listed {node_count} Cloud TPU node(s) in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list Cloud TPU nodes for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2alpha1_tpu_nodes_list]