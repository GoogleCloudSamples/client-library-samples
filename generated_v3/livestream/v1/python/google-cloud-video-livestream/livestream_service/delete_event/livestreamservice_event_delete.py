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

# [START livestream_v1_livestreamservice_event_delete]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1

client = live_stream_v1.LivestreamServiceClient()


def delete_event(
    project_id: str, location_id: str, channel_id: str, event_id: str
) -> None:
    """Deletes an event resource from a channel.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the channel and event reside (for example, 'us-central1').
        channel_id: The identifier of the parent channel containing the event.
        event_id: The identifier of the event to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/channels/{channel_id}/events/{event_id}"

    try:
        client.delete_event(name=name)
        print(f"Deleted event: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete event {event_id} in channel {channel_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END livestream_v1_livestreamservice_event_delete]