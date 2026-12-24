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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_usereventservice_write_user_event]
import com.google.cloud.discoveryengine.v1alpha.UserEvent;
import com.google.cloud.discoveryengine.v1alpha.UserEventServiceClient;
import com.google.cloud.discoveryengine.v1alpha.UserEventServiceSettings;
import com.google.cloud.discoveryengine.v1alpha.WriteUserEventRequest;

public class WriteUserEvent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";

    writeUserEvent(projectId, locationId, dataStoreId);
  }

  public static void writeUserEvent(String projectId, String locationId, String dataStoreId)
      throws Exception {
    UserEventServiceSettings.Builder settingsBuilder =
        UserEventServiceSettings.newHttpJsonBuilder();
    if (!"global".equalsIgnoreCase(locationId)) {
      settingsBuilder.setEndpoint(
          String.format("%s-discoveryengine.googleapis.com:443", locationId));
    }
    UserEventServiceSettings settings = settingsBuilder.build();

    try (UserEventServiceClient client = UserEventServiceClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      UserEvent userEvent =
          UserEvent.newBuilder()
              .setEventType("view-home-page")
              .setUserPseudoId("visitor-123")
              .build();

      WriteUserEventRequest request =
          WriteUserEventRequest.newBuilder()
              .setParent(parent)
              .setUserEvent(userEvent)
              .build();

      UserEvent response = client.writeUserEvent(request);
      System.out.printf("Successfully wrote user event: %s%n", response.getEventType());
    }
  }
}
// [END discoveryengine_v1alpha_usereventservice_write_user_event]