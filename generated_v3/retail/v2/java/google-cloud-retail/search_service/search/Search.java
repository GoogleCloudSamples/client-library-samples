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

package com.google.cloud.retail.v2;

// [START retail_v2_searchservice_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.SearchRequest;
import com.google.cloud.retail.v2.SearchResponse;
import com.google.cloud.retail.v2.SearchServiceClient;
import java.io.IOException;

public class Search {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    search(projectId, locationId);
  }

  public static void search(String projectId, String locationId) throws Exception {
    String visitorId = "example-visitor-id";
    String placement =
        String.format(
            "projects/%s/locations/%s/catalogs/default_catalog/servingConfigs/default_serving_config",
            projectId, locationId);

    try (SearchServiceClient client = SearchServiceClient.create()) {
      SearchRequest request =
          SearchRequest.newBuilder()
              .setPlacement(placement)
              .setVisitorId(visitorId)
              .setQuery("shoes")
              .setPageSize(10)
              .build();

      for (SearchResponse.SearchResult result : client.search(request).iterateAll()) {
        System.out.println("Product ID: " + result.getId());
        System.out.println("Product title: " + result.getProduct().getTitle());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: Search request failed for placement %s in project %s: %s",
              placement, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2_searchservice_search]