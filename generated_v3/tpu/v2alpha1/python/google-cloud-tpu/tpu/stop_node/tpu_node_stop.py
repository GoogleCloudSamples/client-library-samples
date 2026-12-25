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

# [START tpu_v2alpha1_tpu_stop_node]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2alpha1

client = tpu_v2alpha1.TpuClient()


def stop_node(project_id: str, location_id: str, node_id: str) -> None:
    """Stops a running Cloud TPU node.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone or location for the TPU node (for
          example, 'us-central1-a').
        node_id: The identifier of the TPU node to stop.
    """
    name = f"projects/{project_id}/locations/{location_id}/nodes/{node_id}"
    request = tpu_v2alpha1.StopNodeRequest(name=name)

    try:
        # StopNode is a long-running operation; wait for it to complete.
        operation = client.stop_node(request=request)
        response = operation.result()
        print(f"Stopped TPU node: {response.name}")
        print(f"Current state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to stop TPU node project_id={project_id} "
            f"location_id={location_id} node_id={node_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2alpha1_tpu_stop_node]