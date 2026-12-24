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

# [START tpu_v2alpha1_tpu_start_node]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2alpha1

client = tpu_v2alpha1.TpuClient()


def start_node(project_id: str, location_id: str, node_id: str) -> None:
    """Starts a stopped Cloud TPU node.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone hosting the TPU node.
        node_id: The ID of the TPU node to start.
    """
    name = f"projects/{project_id}/locations/{location_id}/nodes/{node_id}"
    request = tpu_v2alpha1.StartNodeRequest(name=name)

    try:
        # StartNode initiates a long-running operation
        operation = client.start_node(request=request)
        response = operation.result()
        print(f"TPU node started: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to start TPU node project_id={project_id} "
            f"location_id={location_id} node_id={node_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2alpha1_tpu_start_node]