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

# [START livestream_v1_livestreamservice_input_update]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1
from google.protobuf import field_mask_pb2

client = live_stream_v1.LivestreamServiceClient()


def update_input(project_id: str, location_id: str, input_id: str) -> None:
    """Update an existing input resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Input is located (for
          example, "us-central1").
        input_id: The identifier of the existing Input resource.
    """
    input = live_stream_v1.Input(
        name=f"projects/{project_id}/locations/{location_id}/inputs/{input_id}",
        tier=live_stream_v1.Input.Tier.UHD,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["tier"])

    try:
        operation = client.update_input(input=input, update_mask=update_mask)
        response = operation.result()
        print(f"Updated input: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update input {input_id} in projects/{project_id}/locations/{location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_input_update]