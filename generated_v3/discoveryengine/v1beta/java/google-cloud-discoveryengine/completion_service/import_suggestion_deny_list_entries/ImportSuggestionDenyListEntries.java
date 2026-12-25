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

// [START discoveryengine_v1beta_completionservice_import_suggestion_deny_list_entries]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.discoveryengine.v1beta.CompletionServiceClient;
import com.google.cloud.discoveryengine.v1beta.DataStoreName;
import com.google.cloud.discoveryengine.v1beta.ImportSuggestionDenyListEntriesMetadata;
import com.google.cloud.discoveryengine.v1beta.ImportSuggestionDenyListEntriesRequest;
import com.google.cloud.discoveryengine.v1beta.ImportSuggestionDenyListEntriesResponse;
import com.google.cloud.discoveryengine.v1beta.SuggestionDenyListEntry;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportSuggestionDenyListEntries {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String dataStoreId = "example-data-store-id";
    importSuggestionDenyListEntries(projectId, locationId, collectionId, dataStoreId);
  }

  public static void importSuggestionDenyListEntries(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws Exception {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      String parent =
          DataStoreName.ofProjectLocationCollectionDataStoreName(
                  projectId, locationId, collectionId, dataStoreId)
              .toString();

      SuggestionDenyListEntry entry =
          SuggestionDenyListEntry.newBuilder()
              .setBlockPhrase("example-block-phrase")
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

      // Submit the import operation and wait for completion.
      OperationFuture<
              ImportSuggestionDenyListEntriesResponse, ImportSuggestionDenyListEntriesMetadata>
          operationFuture = client.importSuggestionDenyListEntriesAsync(request);

      ImportSuggestionDenyListEntriesResponse response = operationFuture.get(5, TimeUnit.MINUTES);

      System.out.printf("Imported entries count: %d%n", response.getImportedEntriesCount());
      if (response.getFailedEntriesCount() > 0) {
        System.err.printf(
            "error: project_id=%s location=%s data_store_id=%s failed_entries_count=%d%n",
            projectId, locationId, dataStoreId, response.getFailedEntriesCount());
        throw new IllegalStateException(
            "Import completed with unimported entries: " + response.getFailedEntriesCount());
      }
    }
  }
}
// [END discoveryengine_v1beta_completionservice_import_suggestion_deny_list_entries]