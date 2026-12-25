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

# [START livestream_v1_livestreamservice_channel_delete]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1

client = live_stream_v1.LivestreamServiceClient()


def delete_channel(project_id: str, location_id: str, channel_id: str) -> None:
    """Deletes an existing channel.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        channel_id: The identifier of the channel to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/channels/{channel_id}"

    try:
        # DeleteChannel initiates a long-running operation
        operation = client.delete_channel(name=name)
        operation.result()
        print(f"Deleted channel: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete channel {channel_id} in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_channel_delete]