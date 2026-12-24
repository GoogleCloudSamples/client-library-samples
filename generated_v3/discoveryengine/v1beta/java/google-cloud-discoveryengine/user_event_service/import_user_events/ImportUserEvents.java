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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_usereventservice_import_user_events]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.discoveryengine.v1beta.ImportUserEventsMetadata;
import com.google.cloud.discoveryengine.v1beta.ImportUserEventsRequest;
import com.google.cloud.discoveryengine.v1beta.ImportUserEventsResponse;
import com.google.cloud.discoveryengine.v1beta.SearchInfo;
import com.google.cloud.discoveryengine.v1beta.UserEvent;
import com.google.cloud.discoveryengine.v1beta.UserEventServiceClient;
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

      UserEvent userEvent =
          UserEvent.newBuilder()
              .setEventType("search")
              .setUserPseudoId("example-user-pseudo-id")
              .setSearchInfo(SearchInfo.newBuilder().setSearchQuery("example query").build())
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

      OperationFuture<ImportUserEventsResponse, ImportUserEventsMetadata> future =
          client.importUserEventsAsync(request);

      // Operation runs asynchronously; wait for completion
      ImportUserEventsResponse response = future.get(5, TimeUnit.MINUTES);
      System.out.printf("Import completed successfully.%n");
      System.out.printf("Joined events count: %d%n", response.getJoinedEventsCount());
    }
  }
}
// [END discoveryengine_v1beta_usereventservice_import_user_events]