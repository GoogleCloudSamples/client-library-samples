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

# [START livestream_v1_livestreamservice_channel_create]
import sys

import google.api_core.exceptions
from google.cloud.video import live_stream_v1 as livestream_v1

client = livestream_v1.LivestreamServiceClient()


def create_channel(
    project_id: str, location_id: str, channel_id: str, input_id: str
) -> None:
    """Creates a channel in the Google Cloud Livestream API.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        channel_id: The caller-chosen ID of the channel to create (for example, 'example-channel'). Must be 1-63 characters, begin and end with a lowercase letter or number, and contain only lowercase letters, numbers, and hyphens.
        input_id: The ID of an existing Input resource to attach to the channel (for example, 'example-input').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    video_codec = livestream_v1.VideoStream.H264CodecSettings(
        profile="high",
        bitrate_bps=3000000,
        frame_rate=30,
        height_pixels=720,
        width_pixels=1280,
    )
    video_stream = livestream_v1.ElementaryStream(
        key="es_video",
        video_stream=livestream_v1.VideoStream(h264=video_codec),
    )
    audio_stream = livestream_v1.ElementaryStream(
        key="es_audio",
        audio_stream=livestream_v1.AudioStream(
            codec="aac",
            channel_count=2,
            bitrate_bps=64000,
        ),
    )
    mux_video = livestream_v1.MuxStream(
        key="mux_video",
        container="fmp4",
        elementary_streams=["es_video"],
    )
    mux_audio = livestream_v1.MuxStream(
        key="mux_audio",
        container="fmp4",
        elementary_streams=["es_audio"],
    )
    manifest = livestream_v1.Manifest(
        file_name="manifest.m3u8",
        type_=livestream_v1.Manifest.ManifestType.HLS,
        mux_streams=["mux_video", "mux_audio"],
        max_segment_count=5,
    )
    input_attachment = livestream_v1.InputAttachment(
        key="example-input-attachment",
        input=f"projects/{project_id}/locations/{location_id}/inputs/{input_id}",
    )
    output = livestream_v1.Channel.Output(
        uri="gs://example-channel-bucket/live-output/"
    )

    channel = livestream_v1.Channel(
        output=output,
        input_attachments=[input_attachment],
        elementary_streams=[video_stream, audio_stream],
        mux_streams=[mux_video, mux_audio],
        manifests=[manifest],
    )

    try:
        operation = client.create_channel(
            parent=parent,
            channel=channel,
            channel_id=channel_id,
        )
        response = operation.result()
        print(f"Channel created: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create channel (project_id={project_id}, location_id={location_id}, channel_id={channel_id}, input_id={input_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END livestream_v1_livestreamservice_channel_create]