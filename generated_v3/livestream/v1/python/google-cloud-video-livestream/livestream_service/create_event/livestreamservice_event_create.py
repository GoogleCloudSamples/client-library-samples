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

# [START livestream_v1_livestreamservice_event_create]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1
from google.protobuf import duration_pb2

client = live_stream_v1.LivestreamServiceClient()


def create_event(
    project_id: str, location_id: str, channel_id: str, event_id: str
) -> None:
    """Creates an event for an existing channel.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the channel is located (for example, 'us-central1').
        channel_id: The resource ID of the existing Channel (for example, 'example-channel-id').
        event_id: Caller-specified ID of the event to create (for example, 'example-event-id'). Must be 1-63 characters, start and end with a lowercase letter or digit, and contain only lowercase letters, digits, and hyphens.
    """
    parent = f"projects/{project_id}/locations/{location_id}/channels/{channel_id}"
    event = live_stream_v1.Event(
        execute_now=True,
        ad_break=live_stream_v1.Event.AdBreakTask(
            duration=duration_pb2.Duration(seconds=30)
        ),
    )

    try:
        response = client.create_event(
            parent=parent,
            event=event,
            event_id=event_id,
        )
        print(f"Created event: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create event for project_id={project_id}, "
            f"location_id={location_id}, channel_id={channel_id}, "
            f"event_id={event_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_event_create]