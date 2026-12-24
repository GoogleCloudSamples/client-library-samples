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

# [START livestream_v1_livestreamservice_channel_update]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1
from google.protobuf import field_mask_pb2

client = live_stream_v1.LivestreamServiceClient()


def update_channel(project_id: str, location_id: str, channel_id: str) -> None:
    """Update the log configuration of a Live Stream channel.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the channel is located.
        channel_id: The identifier of the channel to update.
    """
    channel = live_stream_v1.Channel(
        name=f"projects/{project_id}/locations/{location_id}/channels/{channel_id}",
        log_config=live_stream_v1.LogConfig(
            log_severity=live_stream_v1.LogConfig.LogSeverity.INFO
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["log_config"])

    try:
        operation = client.update_channel(
            channel=channel,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Channel ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Log Severity: {response.log_config.log_severity.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update channel {channel_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_channel_update]