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

// [START discoveryengine_v1beta_completionservice_complete_query]
import com.google.cloud.discoveryengine.v1beta.CompleteQueryRequest;
import com.google.cloud.discoveryengine.v1beta.CompleteQueryResponse;
import com.google.cloud.discoveryengine.v1beta.CompletionServiceClient;
import com.google.cloud.discoveryengine.v1beta.DataStoreName;

public class CompleteQuery {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    completeQuery(projectId, locationId, dataStoreId);
  }

  public static void completeQuery(String projectId, String locationId, String dataStoreId)
      throws Exception {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      String query = "goog";
      String dataStore =
          DataStoreName.ofProjectLocationDataStoreName(projectId, locationId, dataStoreId).toString();

      CompleteQueryRequest request =
          CompleteQueryRequest.newBuilder()
              .setDataStore(dataStore)
              .setQuery(query)
              .build();

      CompleteQueryResponse response = client.completeQuery(request);

      System.out.println("Query Suggestions Count: " + response.getQuerySuggestionsCount());
      System.out.println("Tail Match Triggered: " + response.getTailMatchTriggered());
      for (CompleteQueryResponse.QuerySuggestion suggestion : response.getQuerySuggestionsList()) {
        System.out.println("Suggestion: " + suggestion.getSuggestion());
      }
    }
  }
}
// [END discoveryengine_v1beta_completionservice_complete_query]