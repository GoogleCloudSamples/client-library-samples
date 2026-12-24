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

// [START discoveryengine_v1alpha_usereventservice_import_user_events]
import com.google.cloud.discoveryengine.v1alpha.ImportUserEventsRequest;
import com.google.cloud.discoveryengine.v1alpha.ImportUserEventsResponse;
import com.google.cloud.discoveryengine.v1alpha.UserEvent;
import com.google.cloud.discoveryengine.v1alpha.UserEventServiceClient;
import com.google.protobuf.Timestamp;
import java.time.Instant;

public class ImportUserEvents {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    importUserEvents(projectId, locationId, dataStoreId);
  }

  /** Imports user events into a Discovery Engine data store. */
  public static void importUserEvents(String projectId, String locationId, String dataStoreId)
      throws Exception {
    try (UserEventServiceClient client = UserEventServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      Timestamp eventTime =
          Timestamp.newBuilder().setSeconds(Instant.now().getEpochSecond()).build();

      UserEvent userEvent =
          UserEvent.newBuilder()
              .setEventType("view-home-page")
              .setUserPseudoId("example-user-123")
              .setEventTime(eventTime)
              .build();

      ImportUserEventsRequest.InlineSource inlineSource =
          ImportUserEventsRequest.InlineSource.newBuilder()
              .addUserEvents(userEvent)
              .build();

      ImportUserEventsRequest request =
          ImportUserEventsRequest.newBuilder()
              .setParent(parent)
              .setInlineSource(inlineSource)
              .build();

      ImportUserEventsResponse response = client.importUserEventsAsync(request).get();
      System.out.printf("Joined Events Count: %d%n", response.getJoinedEventsCount());
      System.out.printf("Unjoined Events Count: %d%n", response.getUnjoinedEventsCount());
    }
  }
}
// [END discoveryengine_v1alpha_usereventservice_import_user_events]