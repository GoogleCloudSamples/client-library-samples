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

package com.google.cloud.eventarc.v1;

// [START eventarc_v1_eventarc_messagebus_delete]
import com.google.cloud.eventarc.v1.DeleteMessageBusRequest;
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.cloud.eventarc.v1.MessageBusName;
import java.util.concurrent.TimeUnit;

public class DeleteMessageBus {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String messageBusId = "example-message-bus-id";
    deleteMessageBus(projectId, locationId, messageBusId);
  }

  public static void deleteMessageBus(String projectId, String locationId, String messageBusId)
      throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      String name = MessageBusName.of(projectId, locationId, messageBusId).toString();
      DeleteMessageBusRequest request =
          DeleteMessageBusRequest.newBuilder().setName(name).build();
      // DeleteMessageBus is a long-running operation; wait for deletion to complete.
      client.deleteMessageBusAsync(request).get(3, TimeUnit.MINUTES);
      System.out.printf("Deleted message bus: %s%n", name);
    }
  }
}
// [END eventarc_v1_eventarc_messagebus_delete]