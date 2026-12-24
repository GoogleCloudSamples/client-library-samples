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

// [START discoveryengine_v1alpha_sitesearchengineservice_targetsites_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1alpha.ListTargetSitesRequest;
import com.google.cloud.discoveryengine.v1alpha.SiteSearchEngineServiceClient;
import com.google.cloud.discoveryengine.v1alpha.TargetSite;

public class ListTargetSites {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    listTargetSites(projectId, locationId, dataStoreId);
  }

  public static void listTargetSites(String projectId, String locationId, String dataStoreId)
      throws Exception {
    try (SiteSearchEngineServiceClient client = SiteSearchEngineServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s/siteSearchEngine",
              projectId, locationId, dataStoreId);

      ListTargetSitesRequest request =
          ListTargetSitesRequest.newBuilder()
              .setParent(parent)
              .build();

      for (TargetSite targetSite : client.listTargetSites(request).iterateAll()) {
        System.out.println("Target site: " + targetSite.getName());
        System.out.println("URI pattern: " + targetSite.getProvidedUriPattern());
        System.out.println("Type: " + targetSite.getType());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListTargetSites request failed for data store "
              + dataStoreId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1alpha_sitesearchengineservice_targetsites_list]