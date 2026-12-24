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

// [START discoveryengine_v1beta_searchservice_lite_search]
import com.google.cloud.discoveryengine.v1beta.SearchRequest;
import com.google.cloud.discoveryengine.v1beta.SearchResponse;
import com.google.cloud.discoveryengine.v1beta.SearchServiceClient;
import com.google.cloud.discoveryengine.v1beta.SearchServiceSettings;

public class SearchLite {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String engineId = "example-engine-id";
    String locationId = "global";
    String query = "Google";
    searchLite(projectId, engineId, locationId, query);
  }

  /**
   * Performs a lite search query against a Discovery Engine public website serving configuration.
   */
  public static void searchLite(String projectId, String engineId, String locationId, String query)
      throws Exception {
    SearchServiceSettings.Builder settingsBuilder = SearchServiceSettings.newBuilder();
    if (locationId != null && !locationId.isEmpty() && !"global".equals(locationId)) {
      settingsBuilder.setEndpoint(locationId + "-discoveryengine.googleapis.com:443");
    }

    try (SearchServiceClient client = SearchServiceClient.create(settingsBuilder.build())) {
      String servingConfig =
          String.format(
              "projects/%s/locations/%s/collections/default_collection/engines/%s/servingConfigs/default_serving_config",
              projectId, locationId, engineId);

      SearchRequest.Builder requestBuilder =
          SearchRequest.newBuilder().setServingConfig(servingConfig).setPageSize(10);
      if (query != null && !query.isEmpty()) {
        requestBuilder.setQuery(query);
      }

      SearchServiceClient.SearchLitePagedResponse response =
          client.searchLite(requestBuilder.build());
      System.out.printf("Total Size: %d%n", response.getPage().getResponse().getTotalSize());
      for (SearchResponse.SearchResult result : response.iterateAll()) {
        System.out.printf("Result ID: %s%n", result.getId());
      }
    }
  }
}
// [END discoveryengine_v1beta_searchservice_lite_search]