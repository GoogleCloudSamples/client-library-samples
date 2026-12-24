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

// [START livestream_v1_livestreamservice_channel_delete]
import com.google.cloud.video.livestream.v1.ChannelName;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import java.util.concurrent.TimeUnit;

public class DeleteChannel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String channelId = "example-channel-id";
    deleteChannel(projectId, locationId, channelId);
  }

  public static void deleteChannel(String projectId, String locationId, String channelId)
      throws Exception {
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      String name = ChannelName.of(projectId, locationId, channelId).toString();
      // Channel deletion is a long-running operation.
      client.deleteChannelAsync(name).get(10, TimeUnit.MINUTES);
      System.out.println("Deleted channel: " + name);
    }
  }
}
// [END livestream_v1_livestreamservice_channel_delete]