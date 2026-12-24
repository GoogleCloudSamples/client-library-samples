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

// [START discoveryengine_v1alpha_completionservice_import_suggestion_deny_list_entries]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.discoveryengine.v1alpha.CompletionServiceClient;
import com.google.cloud.discoveryengine.v1alpha.ImportSuggestionDenyListEntriesMetadata;
import com.google.cloud.discoveryengine.v1alpha.ImportSuggestionDenyListEntriesRequest;
import com.google.cloud.discoveryengine.v1alpha.ImportSuggestionDenyListEntriesResponse;
import com.google.cloud.discoveryengine.v1alpha.SuggestionDenyListEntry;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportSuggestionDenyListEntries {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "example-collection-id";
    String dataStoreId = "example-data-store-id";
    importSuggestionDenyListEntries(projectId, locationId, collectionId, dataStoreId);
  }

  public static void importSuggestionDenyListEntries(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws Exception {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataStores/%s",
              projectId, locationId, collectionId, dataStoreId);

      SuggestionDenyListEntry entry =
          SuggestionDenyListEntry.newBuilder()
              .setBlockPhrase("denied_query")
              .setMatchOperator(SuggestionDenyListEntry.MatchOperator.EXACT_MATCH)
              .build();

      ImportSuggestionDenyListEntriesRequest.InlineSource inlineSource =
          ImportSuggestionDenyListEntriesRequest.InlineSource.newBuilder()
              .addEntries(entry)
              .build();

      ImportSuggestionDenyListEntriesRequest request =
          ImportSuggestionDenyListEntriesRequest.newBuilder()
              .setParent(parent)
              .setInlineSource(inlineSource)
              .build();

      OperationFuture<
              ImportSuggestionDenyListEntriesResponse, ImportSuggestionDenyListEntriesMetadata>
          future = client.importSuggestionDenyListEntriesAsync(request);

      ImportSuggestionDenyListEntriesResponse response = future.get(5, TimeUnit.MINUTES);

      System.out.println("Imported entries count: " + response.getImportedEntriesCount());
    }
  }
}
// [END discoveryengine_v1alpha_completionservice_import_suggestion_deny_list_entries]