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

# [START tpu_v2_tpu_guestattributes_get]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2

client = tpu_v2.TpuClient()


def get_guest_attributes(project_id: str, location_id: str, node_id: str) -> None:
    """Retrieves the guest attributes for a Cloud TPU node.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone or location for the TPU node (for example, 'us-central1-a').
        node_id: The ID of the TPU node.
    """
    name = f"projects/{project_id}/locations/{location_id}/nodes/{node_id}"

    request = tpu_v2.GetGuestAttributesRequest(
        name=name,
    )

    try:
        response = client.get_guest_attributes(request=request)
        print(f"Retrieved guest attributes for: {name}")
        for guest_attribute in response.guest_attributes:
            print(f"Query path: {guest_attribute.query_path}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve guest attributes for project_id={project_id} "
            f"location_id={location_id} node_id={node_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2_tpu_guestattributes_get]