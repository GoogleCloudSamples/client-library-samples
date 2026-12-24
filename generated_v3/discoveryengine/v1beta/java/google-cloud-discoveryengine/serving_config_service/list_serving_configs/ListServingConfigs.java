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

// [START discoveryengine_v1beta_servingconfigservice_servingconfigs_list]
import com.google.cloud.discoveryengine.v1beta.DataStoreName;
import com.google.cloud.discoveryengine.v1beta.ServingConfig;
import com.google.cloud.discoveryengine.v1beta.ServingConfigServiceClient;
import java.io.IOException;

public class ListServingConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    listServingConfigs(projectId, locationId, dataStoreId);
  }

  public static void listServingConfigs(
      String projectId, String locationId, String dataStoreId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String parent =
          DataStoreName.ofProjectLocationDataStoreName(projectId, locationId, dataStoreId)
              .toString();

      int count = 0;
      for (ServingConfig element : client.listServingConfigs(parent).iterateAll()) {
        count++;
        System.out.println("Serving config name: " + element.getName());
        System.out.println("Display name: " + element.getDisplayName());
      }
      System.out.println("Total serving configs listed: " + count);
    }
  }
}
// [END discoveryengine_v1beta_servingconfigservice_servingconfigs_list]