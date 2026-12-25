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

// [START livestream_v1_livestreamservice_dvrsession_get]
import com.google.cloud.video.livestream.v1.DvrSession;
import com.google.cloud.video.livestream.v1.DvrSessionName;
import com.google.cloud.video.livestream.v1.GetDvrSessionRequest;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import java.io.IOException;

public class GetDvrSession {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String channelId = "example-channel-id";
    String dvrSessionId = "example-dvr-session-id";

    getDvrSession(projectId, locationId, channelId, dvrSessionId);
  }

  public static void getDvrSession(
      String projectId, String locationId, String channelId, String dvrSessionId)
      throws IOException {
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      String name =
          DvrSessionName.of(projectId, locationId, channelId, dvrSessionId).toString();

      GetDvrSessionRequest request = GetDvrSessionRequest.newBuilder().setName(name).build();

      DvrSession response = client.getDvrSession(request);
      System.out.println("Retrieved DVR session: " + response.getName());
    }
  }
}
// [END livestream_v1_livestreamservice_dvrsession_get]