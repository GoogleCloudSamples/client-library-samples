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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_usereventservice_write_user_event]
import com.google.cloud.discoveryengine.v1.SearchInfo;
import com.google.cloud.discoveryengine.v1.UserEvent;
import com.google.cloud.discoveryengine.v1.UserEventServiceClient;
import com.google.cloud.discoveryengine.v1.WriteUserEventRequest;

public class WriteUserEvent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    writeUserEvent(projectId, locationId, dataStoreId);
  }

  /** Writes a user event to the specified Discovery Engine data store. */
  public static void writeUserEvent(String projectId, String locationId, String dataStoreId)
      throws Exception {
    try (UserEventServiceClient client = UserEventServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      UserEvent userEvent =
          UserEvent.newBuilder()
              .setEventType("search")
              .setUserPseudoId("example-visitor-id")
              .setSearchInfo(SearchInfo.newBuilder().setSearchQuery("example query").build())
              .build();

      WriteUserEventRequest request =
          WriteUserEventRequest.newBuilder()
              .setParent(parent)
              .setUserEvent(userEvent)
              .build();

      UserEvent response = client.writeUserEvent(request);
      System.out.println("Event Type: " + response.getEventType());
      System.out.println("User Pseudo ID: " + response.getUserPseudoId());
    }
  }
}
// [END discoveryengine_v1_usereventservice_write_user_event]