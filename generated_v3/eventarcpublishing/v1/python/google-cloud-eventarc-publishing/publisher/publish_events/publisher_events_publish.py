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

# [START eventarcpublishing_v1_publisher_publish_events]
import sys

import google.api_core.exceptions
from google.cloud import eventarc_publishing_v1


def publish_events(project_id: str, location_id: str, channel_id: str) -> None:
    """Publishes CloudEvents to an Eventarc channel.

    Args:
        project_id: The Google Cloud project ID hosting the Eventarc channel.
        location_id: The Google Cloud region where the Eventarc channel resides
          (for example, 'us-central1').
        channel_id: The resource ID of the subscriber's Eventarc channel.
    """
    client = eventarc_publishing_v1.PublisherClient()

    channel = f"projects/{project_id}/locations/{location_id}/channels/{channel_id}"
    text_events = [
        (
            '{"specversion": "1.0",'
            ' "type": "com.example.event",'
            ' "source": "//example-publisher",'
            ' "id": "1234",'
            ' "datacontenttype": "application/json",'
            ' "data": {"message": "example event data"}}'
        )
    ]

    request = eventarc_publishing_v1.PublishEventsRequest(
        channel=channel,
        text_events=text_events,
    )

    try:
        client.publish_events(request=request)
        print(f"Events published successfully to channel: {channel}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to publish events to project={project_id} location={location_id} channel={channel_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END eventarcpublishing_v1_publisher_publish_events]