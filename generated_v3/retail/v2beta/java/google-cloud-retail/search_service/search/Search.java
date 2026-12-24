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

// [START retail_v2beta_searchservice_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.SearchRequest;
import com.google.cloud.retail.v2beta.SearchResponse;
import com.google.cloud.retail.v2beta.SearchServiceClient;

public class Search {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String visitorId = "example-visitor-id";
    String locationId = "global";
    search(projectId, visitorId, locationId);
  }

  public static void search(String projectId, String visitorId, String locationId)
      throws Exception {
    try (SearchServiceClient client = SearchServiceClient.create()) {
      String placement =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/servingConfigs/default_serving_config",
              projectId, locationId);
      String query = "shoes";

      SearchRequest request =
          SearchRequest.newBuilder()
              .setPlacement(placement)
              .setVisitorId(visitorId)
              .setQuery(query)
              .setPageSize(10)
              .build();

      try {
        SearchServiceClient.SearchPagedResponse response = client.search(request);
        for (SearchResponse.SearchResult result : response.iterateAll()) {
          System.out.println("Product ID: " + result.getProduct().getId());
          System.out.println("Product title: " + result.getProduct().getTitle());
        }
      } catch (ApiException e) {
        System.err.println(
            "Error: Search request failed for serving config default_serving_config in project "
                + projectId
                + " at location "
                + locationId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END retail_v2beta_searchservice_search]