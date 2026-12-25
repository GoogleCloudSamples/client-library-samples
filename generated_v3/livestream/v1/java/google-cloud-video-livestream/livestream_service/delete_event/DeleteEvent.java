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

// [START livestream_v1_livestreamservice_event_delete]
import com.google.cloud.video.livestream.v1.EventName;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import java.io.IOException;

public class DeleteEvent {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String channelId = "example-channel-id";
    String eventId = "example-event-id";
    deleteEvent(projectId, locationId, channelId, eventId);
  }

  public static void deleteEvent(
      String projectId, String locationId, String channelId, String eventId) throws IOException {
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      String name = EventName.of(projectId, locationId, channelId, eventId).toString();
      client.deleteEvent(name);
      System.out.println("Deleted event: " + name);
    }
  }
}
// [END livestream_v1_livestreamservice_event_delete]