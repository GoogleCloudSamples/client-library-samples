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

# [START tpu_v2_tpu_node_create]
import sys

from google.api_core import exceptions
from google.cloud import tpu_v2


def create_node(project_id: str, location_id: str, node_id: str) -> None:
    """Creates a Cloud TPU node.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (zone) for the TPU node.
        node_id: The unqualified resource name for the new TPU node.
    """
    client = tpu_v2.TpuClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    node = tpu_v2.Node(
        accelerator_type="v5litepod-1",
        runtime_version="v2-alpha-tpuv5-lite",
    )

    try:
        operation = client.create_node(
            parent=parent,
            node_id=node_id,
            node=node,
        )
        print("Waiting for TPU node creation operation to complete...")
        response = operation.result()

        print(f"Created TPU node: {response.name}")
        print(f"State: {response.state.name}")
    except (exceptions.ResourceExhausted, exceptions.AlreadyExists) as err:
        print(
            f"error: failed to create TPU node {node_id} in {parent}: {err}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2_tpu_node_create]