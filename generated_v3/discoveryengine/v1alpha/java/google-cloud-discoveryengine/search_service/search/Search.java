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

// [START discoveryengine_v1alpha_searchservice_search]
import com.google.cloud.discoveryengine.v1alpha.SearchRequest;
import com.google.cloud.discoveryengine.v1alpha.SearchResponse;
import com.google.cloud.discoveryengine.v1alpha.SearchServiceClient;
import com.google.cloud.discoveryengine.v1alpha.ServingConfigName;

public class Search {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String servingConfigId = "default_serving_config";
    search(projectId, locationId, dataStoreId, servingConfigId);
  }

  public static void search(
      String projectId, String locationId, String dataStoreId, String servingConfigId)
      throws Exception {
    // Initialize client that will be automatically closed after use.
    try (SearchServiceClient client = SearchServiceClient.create()) {
      String servingConfig =
          ServingConfigName.formatProjectLocationDataStoreServingConfigName(
              projectId, locationId, dataStoreId, servingConfigId);

      SearchRequest request =
          SearchRequest.newBuilder()
              .setServingConfig(servingConfig)
              .setQuery("Google")
              .setPageSize(10)
              .build();

      SearchServiceClient.SearchPagedResponse response = client.search(request);
      System.out.printf("Total size: %d%n", response.getPage().getResponse().getTotalSize());
      for (SearchResponse.SearchResult result : response.iterateAll()) {
        System.out.printf("Result ID: %s%n", result.getId());
        System.out.printf("Document name: %s%n", result.getDocument().getName());
      }
    }
  }
}
// [END discoveryengine_v1alpha_searchservice_search]