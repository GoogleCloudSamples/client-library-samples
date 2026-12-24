// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.livestream.v1;

// [START livestream_v1_livestreamservice_channel_create]
import com.google.cloud.video.livestream.v1.AudioStream;
import com.google.cloud.video.livestream.v1.Channel;
import com.google.cloud.video.livestream.v1.CreateChannelRequest;
import com.google.cloud.video.livestream.v1.ElementaryStream;
import com.google.cloud.video.livestream.v1.InputAttachment;
import com.google.cloud.video.livestream.v1.InputName;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import com.google.cloud.video.livestream.v1.LivestreamServiceSettings;
import com.google.cloud.video.livestream.v1.LocationName;
import com.google.cloud.video.livestream.v1.Manifest;
import com.google.cloud.video.livestream.v1.MuxStream;
import com.google.cloud.video.livestream.v1.VideoStream;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateChannel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String channelId = "example-channel-id";
    String inputId = "example-input-id";
    String bucketName = "example-bucket";
    createChannel(projectId, locationId, channelId, inputId, bucketName);
  }

  /** Creates a Live Stream channel with an attached input and HLS output configuration. */
  public static void createChannel(
      String projectId, String locationId, String channelId, String inputId, String bucketName)
      throws IOException, ExecutionException, InterruptedException {
    try (LivestreamServiceClient client =
        LivestreamServiceClient.create(LivestreamServiceSettings.newHttpJsonBuilder().build())) {
      String parent = LocationName.of(projectId, locationId).toString();
      String outputUri = String.format("gs://%s/outputs/", bucketName);

      InputAttachment inputAttachment =
          InputAttachment.newBuilder()
              .setKey("example-input")
              .setInput(InputName.of(projectId, locationId, inputId).toString())
              .build();

      ElementaryStream videoStream =
          ElementaryStream.newBuilder()
              .setKey("es_video")
              .setVideoStream(
                  VideoStream.newBuilder()
                      .setH264(
                          VideoStream.H264CodecSettings.newBuilder()
                              .setBitrateBps(3000000)
                              .setFrameRate(30)
                              .setWidthPixels(1280)
                              .setHeightPixels(720)
                              .build())
                      .build())
              .build();

      ElementaryStream audioStream =
          ElementaryStream.newBuilder()
              .setKey("es_audio")
              .setAudioStream(
                  AudioStream.newBuilder()
                      .setCodec("aac")
                      .setBitrateBps(64000)
                      .setSampleRateHertz(48000)
                      .build())
              .build();

      MuxStream muxStream =
          MuxStream.newBuilder()
              .setKey("mux_av")
              .setContainer("ts")
              .addElementaryStreams("es_video")
              .addElementaryStreams("es_audio")
              .build();

      Manifest manifest =
          Manifest.newBuilder()
              .setFileName("manifest.m3u8")
              .setType(Manifest.ManifestType.HLS)
              .addMuxStreams("mux_av")
              .build();

      Channel channel =
          Channel.newBuilder()
              .addInputAttachments(inputAttachment)
              .setOutput(Channel.Output.newBuilder().setUri(outputUri).build())
              .addElementaryStreams(videoStream)
              .addElementaryStreams(audioStream)
              .addMuxStreams(muxStream)
              .addManifests(manifest)
              .build();

      CreateChannelRequest request =
          CreateChannelRequest.newBuilder()
              .setParent(parent)
              .setChannelId(channelId)
              .setChannel(channel)
              .build();

      // Create the channel and wait for the long-running operation to complete.
      Channel response = client.createChannelAsync(request).get();
      System.out.println("Channel created: " + response.getName());
      System.out.println("Create time: " + response.getCreateTime());
      System.out.println("Streaming state: " + response.getStreamingState());
    }
  }
}
// [END livestream_v1_livestreamservice_channel_create]