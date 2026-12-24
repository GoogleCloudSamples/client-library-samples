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

# [START tpu_v2_tpu_start_node]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2


def start_node(project_id: str, location_id: str, node_id: str) -> None:
    """Starts a stopped Cloud TPU node.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone or location for the TPU node.
        node_id: The identifier of the TPU node to start.
    """
    client = tpu_v2.TpuClient()
    name = f"projects/{project_id}/locations/{location_id}/nodes/{node_id}"

    request = tpu_v2.StartNodeRequest(
        name=name,
    )

    try:
        operation = client.start_node(request=request)
        response = operation.result()
        print(f"Node ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Accelerator Type: {response.accelerator_type}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to start TPU node {node_id} in {location_id} "
            f"(project {project_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END tpu_v2_tpu_start_node]