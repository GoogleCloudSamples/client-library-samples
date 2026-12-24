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

# [START tpu_v2_tpu_node_update]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2
from google.protobuf import field_mask_pb2

client = tpu_v2.TpuClient()


def update_node(project_id: str, location_id: str, node_id: str) -> None:
    """Updates the description of an existing TPU node.

    Args:
        project_id: Google Cloud project ID.
        location_id: Google Cloud zone for the TPU node.
        node_id: Identifier of the TPU node to update.
    """
    node = tpu_v2.Node(
        name=f"projects/{project_id}/locations/{location_id}/nodes/{node_id}",
        description="Updated TPU node description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_node(node=node, update_mask=update_mask)
        print("Waiting for operation to complete...")
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update TPU node project_id={project_id} "
            f"location_id={location_id} node_id={node_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2_tpu_node_update]