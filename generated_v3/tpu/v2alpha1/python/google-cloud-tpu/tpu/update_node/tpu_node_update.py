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

# [START tpu_v2alpha1_tpu_node_update]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2alpha1
from google.protobuf import field_mask_pb2

client = tpu_v2alpha1.TpuClient()


def update_node(project_id: str, location_id: str, node_id: str) -> None:
    """Updates a Cloud TPU node.

    Args:
        project_id: The ID of the Google Cloud project where the TPU node is located.
        location_id: The Google Cloud zone/location where the TPU node resides (for example, 'us-central1-a').
        node_id: The identifier of the TPU node to update.
    """
    node = tpu_v2alpha1.Node(
        name=f"projects/{project_id}/locations/{location_id}/nodes/{node_id}",
        description="Updated TPU node description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_node(node=node, update_mask=update_mask)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        response = operation.result()
        print(f"Updated TPU node: {response.name}")
        print(f"New description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: update_node failed for project_id={project_id} location_id={location_id} node_id={node_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2alpha1_tpu_node_update]