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

// [START discoveryengine_v1beta_completionservice_purge_suggestion_deny_list_entries]
import com.google.cloud.discoveryengine.v1beta.CompletionServiceClient;
import com.google.cloud.discoveryengine.v1beta.PurgeSuggestionDenyListEntriesRequest;
import com.google.cloud.discoveryengine.v1beta.PurgeSuggestionDenyListEntriesResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class PurgeSuggestionDenyListEntries {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String dataStoreId = "example-data_store_id";
    purgeSuggestionDenyListEntries(projectId, locationId, collectionId, dataStoreId);
  }

  public static void purgeSuggestionDenyListEntries(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws Exception {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataStores/%s",
              projectId, locationId, collectionId, dataStoreId);

      PurgeSuggestionDenyListEntriesRequest request =
          PurgeSuggestionDenyListEntriesRequest.newBuilder().setParent(parent).build();

      // Wait for the long-running operation to complete.
      PurgeSuggestionDenyListEntriesResponse response =
          client.purgeSuggestionDenyListEntriesAsync(request).get();

      System.out.printf("Purge completed successfully. Entries purged: %d%n", response.getPurgeCount());
    }
  }
}
// [END discoveryengine_v1beta_completionservice_purge_suggestion_deny_list_entries]