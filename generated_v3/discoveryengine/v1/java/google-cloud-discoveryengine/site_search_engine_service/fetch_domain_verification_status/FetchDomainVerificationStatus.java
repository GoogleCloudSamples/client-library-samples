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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_sitesearchengineservice_fetch_domain_verification_status]
import com.google.cloud.discoveryengine.v1.FetchDomainVerificationStatusRequest;
import com.google.cloud.discoveryengine.v1.SiteSearchEngineServiceClient;
import com.google.cloud.discoveryengine.v1.TargetSite;
import java.io.IOException;

public class FetchDomainVerificationStatus {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String dataStoreId = "example-data-store-id";
    fetchDomainVerificationStatus(projectId, locationId, collectionId, dataStoreId);
  }

  public static void fetchDomainVerificationStatus(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws Exception {
    try (SiteSearchEngineServiceClient client = SiteSearchEngineServiceClient.create()) {
      String siteSearchEngine =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataStores/%s/siteSearchEngine",
              projectId, locationId, collectionId, dataStoreId);

      FetchDomainVerificationStatusRequest request =
          FetchDomainVerificationStatusRequest.newBuilder()
              .setSiteSearchEngine(siteSearchEngine)
              .setPageSize(50)
              .build();

      SiteSearchEngineServiceClient.FetchDomainVerificationStatusPagedResponse response =
          client.fetchDomainVerificationStatus(request);

      for (TargetSite targetSite : response.iterateAll()) {
        System.out.printf("Target site name: %s%n", targetSite.getName());
        System.out.printf("Provided URI pattern: %s%n", targetSite.getProvidedUriPattern());
      }
    }
  }
}
// [END discoveryengine_v1_sitesearchengineservice_fetch_domain_verification_status]