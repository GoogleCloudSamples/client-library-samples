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

package com.google.cloud.eventarcpublishing.v1;

// [START eventarcpublishing_v1_publisher_publish_events]
import com.google.cloud.eventarc.publishing.v1.PublishEventsRequest;
import com.google.cloud.eventarc.publishing.v1.PublishEventsResponse;
import com.google.cloud.eventarc.publishing.v1.PublisherClient;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class PublishEvents {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String channelId = "example-channel-id";
    publishEvents(projectId, locationId, channelId);
  }

  public static void publishEvents(String projectId, String locationId, String channelId)
      throws IOException {
    try (PublisherClient client = PublisherClient.create()) {
      String channel =
          String.format("projects/%s/locations/%s/channels/%s", projectId, locationId, channelId);
      List<String> textEvents =
          Collections.singletonList(
              "{\"specversion\":\"1.0\","
                  + "\"id\":\"example-event-id\","
                  + "\"source\":\"example-source\","
                  + "\"type\":\"example.event.type\","
                  + "\"datacontenttype\":\"application/json\","
                  + "\"data\":{\"message\":\"Hello world\"}}");

      PublishEventsRequest request =
          PublishEventsRequest.newBuilder()
              .setChannel(channel)
              .addAllTextEvents(textEvents)
              .build();

      PublishEventsResponse response = client.publishEvents(request);
      System.out.println("Events published successfully to channel: " + channel);
    }
  }
}
// [END eventarcpublishing_v1_publisher_publish_events]