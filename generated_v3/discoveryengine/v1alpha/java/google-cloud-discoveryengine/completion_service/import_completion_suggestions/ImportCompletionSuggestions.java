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

// [START discoveryengine_v1alpha_completionservice_import_completion_suggestions]
import com.google.cloud.discoveryengine.v1alpha.BigQuerySource;
import com.google.cloud.discoveryengine.v1alpha.CompletionServiceClient;
import com.google.cloud.discoveryengine.v1alpha.ImportCompletionSuggestionsRequest;
import com.google.cloud.discoveryengine.v1alpha.ImportCompletionSuggestionsResponse;
import java.util.concurrent.TimeUnit;

public class ImportCompletionSuggestions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String dataStoreId = "example-data-store-id";
    String datasetId = "example_dataset";
    String tableId = "example_table";
    importCompletionSuggestions(
        projectId, locationId, collectionId, dataStoreId, datasetId, tableId);
  }

  /** Imports completion suggestions from a BigQuery table into a Discovery Engine data store. */
  public static void importCompletionSuggestions(
      String projectId,
      String locationId,
      String collectionId,
      String dataStoreId,
      String datasetId,
      String tableId)
      throws Exception {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataStores/%s",
              projectId, locationId, collectionId, dataStoreId);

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

      // Submit the long-running operation and wait for completion.
      ImportCompletionSuggestionsResponse response =
          client.importCompletionSuggestionsAsync(request).get(5, TimeUnit.MINUTES);

      System.out.printf(
          "Import operation completed with %d error samples.%n", response.getErrorSamplesCount());
    }
  }
}
// [END discoveryengine_v1alpha_completionservice_import_completion_suggestions]