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

// [START discoveryengine_v1_completionservice_import_completion_suggestions]
import com.google.cloud.discoveryengine.v1.BigQuerySource;
import com.google.cloud.discoveryengine.v1.CompletionServiceClient;
import com.google.cloud.discoveryengine.v1.DataStoreName;
import com.google.cloud.discoveryengine.v1.ImportCompletionSuggestionsRequest;
import com.google.cloud.discoveryengine.v1.ImportCompletionSuggestionsResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportCompletionSuggestions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String dataStoreId = "example-data_store_id";
    importCompletionSuggestions(projectId, locationId, collectionId, dataStoreId);
  }

  /**
   * Imports completion suggestions from BigQuery into a Discovery Engine data store.
   */
  public static void importCompletionSuggestions(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      String parent =
          DataStoreName.ofProjectLocationCollectionDataStoreName(
                  projectId, locationId, collectionId, dataStoreId)
              .toString();

      String datasetId = dataStoreId.replace('-', '_');
      String tableId = "suggestions";

      BigQuerySource bigQuerySource =
          BigQuerySource.newBuilder()
              .setProjectId(projectId)
              .setDatasetId(datasetId)
              .setTableId(tableId)
              .build();

      ImportCompletionSuggestionsRequest request =
          ImportCompletionSuggestionsRequest.newBuilder()
              .setParent(parent)
              .setBigquerySource(bigQuerySource)
              .build();

      // Wait for the long-running operation to complete.
      ImportCompletionSuggestionsResponse response =
          client.importCompletionSuggestionsAsync(request).get(5, TimeUnit.MINUTES);

      if (response.getErrorSamplesCount() > 0) {
        throw new RuntimeException(
            "Import completed with errors: " + response.getErrorSamples(0).getMessage());
      }

      System.out.println("Import completion suggestions operation completed.");
      System.out.printf("Dataset ID: %s%n", datasetId);
      System.out.printf("Table ID: %s%n", tableId);
    }
  }
}
// [END discoveryengine_v1_completionservice_import_completion_suggestions]