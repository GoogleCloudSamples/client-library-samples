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

package com.google.cloud.cloudasset.v1;

// [START cloudasset_v1_assetservice_allresources_search]
import com.google.cloud.asset.v1.AssetServiceClient;
import com.google.cloud.asset.v1.ResourceSearchResult;
import com.google.cloud.asset.v1.SearchAllResourcesRequest;
import java.io.IOException;

public class SearchAllResources {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    searchAllResources(projectId);
  }

  /** Searches Google Cloud resources within a project. */
  public static void searchAllResources(String projectId) throws IOException {
    try (AssetServiceClient client = AssetServiceClient.create()) {
      String scope = String.format("projects/%s", projectId);

      SearchAllResourcesRequest request =
          SearchAllResourcesRequest.newBuilder()
              .setScope(scope)
              .setPageSize(10)
              .build();

      int count = 0;
      for (ResourceSearchResult resource :
          client.searchAllResources(request).getPage().getValues()) {
        System.out.println("Resource name: " + resource.getName());
        System.out.println("Asset type: " + resource.getAssetType());
        count++;
      }
      System.out.println("Total resources returned: " + count);
    }
  }
}
// [END cloudasset_v1_assetservice_allresources_search]