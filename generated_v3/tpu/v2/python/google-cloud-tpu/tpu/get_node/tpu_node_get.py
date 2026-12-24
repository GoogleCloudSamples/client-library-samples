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

# [START tpu_v2_tpu_node_get]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2

client = tpu_v2.TpuClient()


def get_node(project_id: str, location_id: str, node_id: str) -> None:
    """Retrieves details of an existing Cloud TPU node.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (zone) hosting the TPU node.
        node_id: The caller-chosen identifier of the Cloud TPU node.
    """
    name = f"projects/{project_id}/locations/{location_id}/nodes/{node_id}"

    request = tpu_v2.GetNodeRequest(name=name)

    try:
        response = client.get_node(request=request)
        print(f"Node name: {response.name}")
        print(f"Accelerator type: {response.accelerator_type}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve TPU node (project_id={project_id}, "
            f"location_id={location_id}, node_id={node_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2_tpu_node_get]