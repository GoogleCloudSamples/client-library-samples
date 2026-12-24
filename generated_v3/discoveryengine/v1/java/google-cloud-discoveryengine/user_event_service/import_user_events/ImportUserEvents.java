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

// [START discoveryengine_v1_usereventservice_import_user_events]
import com.google.cloud.discoveryengine.v1.DocumentInfo;
import com.google.cloud.discoveryengine.v1.ImportUserEventsRequest;
import com.google.cloud.discoveryengine.v1.ImportUserEventsResponse;
import com.google.cloud.discoveryengine.v1.UserEvent;
import com.google.cloud.discoveryengine.v1.UserEventServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportUserEvents {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String dataStoreId = "example-data_store_id";
    importUserEvents(projectId, locationId, collectionId, dataStoreId);
  }

  public static void importUserEvents(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws Exception {
    try (UserEventServiceClient client = UserEventServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataStores/%s",
              projectId, locationId, collectionId, dataStoreId);

      ImportUserEventsRequest.InlineSource inlineSource =
          ImportUserEventsRequest.InlineSource.newBuilder()
              .addUserEvents(
                  UserEvent.newBuilder()
                      .setEventType("view-item")
                      .setUserPseudoId("example-visitor-id")
                      .addDocuments(DocumentInfo.newBuilder().setId("example-document-id").build())
                      .build())
              .build();

      ImportUserEventsRequest request =
          ImportUserEventsRequest.newBuilder()
              .setParent(parent)
              .setInlineSource(inlineSource)
              .build();

      // Wait for the long-running operation to complete.
      ImportUserEventsResponse response =
          client.importUserEventsAsync(request).get(5, TimeUnit.MINUTES);

      System.out.printf("Imported events count: %d%n", response.getJoinedEventsCount());
    }
  }
}
// [END discoveryengine_v1_usereventservice_import_user_events]