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

# [START livestream_v1_livestreamservice_channel_get]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1

client = live_stream_v1.LivestreamServiceClient()


def get_channel(project_id: str, location_id: str, channel_id: str) -> None:
    """Gets details of an existing Live Stream API channel.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the channel resides (for example, 'us-central1').
        channel_id: The identifier of the channel to retrieve (for example, 'example-channel-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/channels/{channel_id}"

    try:
        response = client.get_channel(name=name)
        print(f"Channel Name: {response.name}")
        print(f"Streaming State: {response.streaming_state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to get channel {channel_id} in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_channel_get]