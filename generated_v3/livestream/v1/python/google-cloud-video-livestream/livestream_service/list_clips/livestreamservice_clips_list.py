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

# [START livestream_v1_livestreamservice_clips_list]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1

client = live_stream_v1.LivestreamServiceClient()


def list_clips(project_id: str, location_id: str, channel_id: str) -> None:
    """Lists clips associated with a specific channel.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the channel is located.
        channel_id: The caller-chosen ID of the Channel to list clips from.
    """
    parent = f"projects/{project_id}/locations/{location_id}/channels/{channel_id}"

    try:
        response = client.list_clips(parent=parent)
        count = 0
        for clip in response:
            count += 1
            print(f"Clip name: {clip.name}")
            print(f"State: {clip.state.name}")
        print(f"Total clips found for channel {channel_id}: {count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list clips for project_id={project_id}, "
            f"location_id={location_id}, channel_id={channel_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_clips_list]