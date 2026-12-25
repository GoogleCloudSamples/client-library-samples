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

// [START discoveryengine_v1beta_sitesearchengineservice_sitesearchengine_get]
import com.google.cloud.discoveryengine.v1beta.GetSiteSearchEngineRequest;
import com.google.cloud.discoveryengine.v1beta.SiteSearchEngine;
import com.google.cloud.discoveryengine.v1beta.SiteSearchEngineName;
import com.google.cloud.discoveryengine.v1beta.SiteSearchEngineServiceClient;
import com.google.cloud.discoveryengine.v1beta.SiteSearchEngineServiceSettings;
import java.io.IOException;

public class GetSiteSearchEngine {

  public static void main(String[] args) throws IOException {
    String locationId = args.length > 0 ? args[0] : "global";
    String projectId = args.length > 1 ? args[1] : "example-project-id";
    String dataStoreId = args.length > 2 ? args[2] : "example-data-store-id";
    getSiteSearchEngine(locationId, projectId, dataStoreId);
  }

  public static void getSiteSearchEngine(
      String locationId, String projectId, String dataStoreId) throws IOException {
    SiteSearchEngineServiceSettings.Builder settingsBuilder =
        SiteSearchEngineServiceSettings.newBuilder();
    if (!"global".equalsIgnoreCase(locationId)) {
      settingsBuilder.setEndpoint(locationId + "-discoveryengine.googleapis.com:443");
    }
    SiteSearchEngineServiceSettings settings = settingsBuilder.build();

    try (SiteSearchEngineServiceClient client = SiteSearchEngineServiceClient.create(settings)) {
      String name =
          SiteSearchEngineName.ofProjectLocationDataStoreName(
                  projectId, locationId, dataStoreId)
              .toString();

      GetSiteSearchEngineRequest request =
          GetSiteSearchEngineRequest.newBuilder().setName(name).build();

      SiteSearchEngine response = client.getSiteSearchEngine(request);
      System.out.println("Retrieved site search engine: " + response.getName());
    }
  }
}
// [END discoveryengine_v1beta_sitesearchengineservice_sitesearchengine_get]