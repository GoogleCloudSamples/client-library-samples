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

# [START livestream_v1_livestreamservice_preview_input]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1

client = live_stream_v1.LivestreamServiceClient()


def preview_input(project_id: str, location_id: str, input_id: str) -> None:
    """Previews an input stream.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the livestream input is located (for example, 'us-central1').
        input_id: The identifier of the Input resource to preview. Sourced from an existing Input resource.
    """
    name = f"projects/{project_id}/locations/{location_id}/inputs/{input_id}"

    try:
        response = client.preview_input(name=name)
        print("Input stream preview initiated successfully.")
        print(f"URI: {response.uri}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: preview_input failed for project_id={project_id} location_id={location_id} input_id={input_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_preview_input]