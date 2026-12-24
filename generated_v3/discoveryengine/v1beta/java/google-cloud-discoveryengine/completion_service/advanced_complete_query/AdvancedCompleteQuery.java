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

// [START discoveryengine_v1beta_completionservice_advanced_complete_query]
import com.google.cloud.discoveryengine.v1beta.AdvancedCompleteQueryRequest;
import com.google.cloud.discoveryengine.v1beta.AdvancedCompleteQueryResponse;
import com.google.cloud.discoveryengine.v1beta.CompletionServiceClient;

public class AdvancedCompleteQuery {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String dataStoreId = "example-data_store_id";
    String locationId = "example-location_id";
    advancedCompleteQuery(projectId, dataStoreId, locationId);
  }

  public static void advancedCompleteQuery(
      String projectId, String dataStoreId, String locationId) throws Exception {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      String query = "goog";
      String completionConfig =
          String.format(
              "projects/%s/locations/%s/dataStores/%s/completionConfig",
              projectId, locationId, dataStoreId);

      AdvancedCompleteQueryRequest request =
          AdvancedCompleteQueryRequest.newBuilder()
              .setCompletionConfig(completionConfig)
              .setQuery(query)
              .build();

      AdvancedCompleteQueryResponse response = client.advancedCompleteQuery(request);

      System.out.println(
          "Query suggestions count: " + response.getQuerySuggestionsCount());
      System.out.println(
          "Tail match triggered: " + response.getTailMatchTriggered());
      for (AdvancedCompleteQueryResponse.QuerySuggestion suggestion :
          response.getQuerySuggestionsList()) {
        System.out.println("Suggestion: " + suggestion.getSuggestion());
      }
    }
  }
}
// [END discoveryengine_v1beta_completionservice_advanced_complete_query]