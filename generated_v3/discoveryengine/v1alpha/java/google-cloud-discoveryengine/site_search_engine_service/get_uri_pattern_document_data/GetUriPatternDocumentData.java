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

// [START discoveryengine_v1alpha_sitesearchengineservice_uripatterndocumentdata_get]
import com.google.cloud.discoveryengine.v1alpha.GetUriPatternDocumentDataRequest;
import com.google.cloud.discoveryengine.v1alpha.GetUriPatternDocumentDataResponse;
import com.google.cloud.discoveryengine.v1alpha.SiteSearchEngineServiceClient;

public class GetUriPatternDocumentData {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String collectionId = "example-collection-id";
    String dataStoreId = "example-data-store-id";
    getUriPatternDocumentData(projectId, locationId, collectionId, dataStoreId);
  }

  public static void getUriPatternDocumentData(
      String projectId, String locationId, String collectionId, String dataStoreId)
      throws Exception {
    try (SiteSearchEngineServiceClient client = SiteSearchEngineServiceClient.create()) {
      String siteSearchEngine =
          String.format(
              "projects/%s/locations/%s/collections/%s/dataStores/%s/siteSearchEngine",
              projectId, locationId, collectionId, dataStoreId);

      GetUriPatternDocumentDataRequest request =
          GetUriPatternDocumentDataRequest.newBuilder()
              .setSiteSearchEngine(siteSearchEngine)
              .build();

      GetUriPatternDocumentDataResponse response = client.getUriPatternDocumentData(request);

      System.out.printf(
          "Retrieved document data for %d URI pattern(s):%n", response.getDocumentDataMapCount());
      response
          .getDocumentDataMapMap()
          .forEach((pattern, data) -> System.out.printf("URI Pattern: %s%n", pattern));
    }
  }
}
// [END discoveryengine_v1alpha_sitesearchengineservice_uripatterndocumentdata_get]