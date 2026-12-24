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

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_completionservice_complete_query]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.CompleteQueryRequest;
import com.google.cloud.retail.v2beta.CompleteQueryResponse;
import com.google.cloud.retail.v2beta.CompletionServiceClient;
import java.io.IOException;

public class CompleteQuery {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    completeQuery(projectId, locationId, catalogId);
  }

  public static void completeQuery(String projectId, String locationId, String catalogId)
      throws Exception {
    try (CompletionServiceClient client = CompletionServiceClient.create()) {
      String catalog =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);
      String query = "shoe";

      CompleteQueryRequest request =
          CompleteQueryRequest.newBuilder()
              .setCatalog(catalog)
              .setQuery(query)
              .setMaxSuggestions(5)
              .build();

      CompleteQueryResponse response = client.completeQuery(request);
      for (CompleteQueryResponse.CompletionResult result : response.getCompletionResultsList()) {
        System.out.println("Suggestion: " + result.getSuggestion());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CompleteQuery request failed for catalog %s in location %s in project %s: %s",
              catalogId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2beta_completionservice_complete_query]