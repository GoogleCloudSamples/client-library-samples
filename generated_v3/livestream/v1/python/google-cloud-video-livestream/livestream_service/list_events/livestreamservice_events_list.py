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

# [START livestream_v1_livestreamservice_events_list]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1


def list_events(project_id: str, location_id: str, channel_id: str) -> None:
    """Lists events for a given Livestream channel.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Livestream channel is located (for example, 'us-central1').
        channel_id: The caller-chosen resource ID of the parent Channel. Must be 1-63 characters, beginning and ending with a lowercase letter or number, and containing only lowercase letters, numbers, and hyphens (for example, 'example-channel').
    """
    client = live_stream_v1.LivestreamServiceClient()
    parent = f"projects/{project_id}/locations/{location_id}/channels/{channel_id}"

    try:
        response = client.list_events(parent=parent)
        count = 0
        for event in response:
            count += 1
            print(
                f"Event: {event.name}, Create Time: {event.create_time}, State: {event.state.name}"
            )
        print(f"Listed {count} event(s) for channel {channel_id}.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list events for project={project_id} location={location_id} channel={channel_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_events_list]