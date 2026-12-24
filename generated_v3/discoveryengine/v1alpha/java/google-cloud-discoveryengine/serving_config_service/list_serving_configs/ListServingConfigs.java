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

// [START discoveryengine_v1alpha_servingconfigservice_servingconfigs_list]
import com.google.cloud.discoveryengine.v1alpha.ListServingConfigsRequest;
import com.google.cloud.discoveryengine.v1alpha.ServingConfig;
import com.google.cloud.discoveryengine.v1alpha.ServingConfigServiceClient;
import java.io.IOException;

public class ListServingConfigs {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String projectId = "example-project_id";
    listServingConfigs(locationId, dataStoreId, projectId);
  }

  public static void listServingConfigs(
      String locationId, String dataStoreId, String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      ListServingConfigsRequest request =
          ListServingConfigsRequest.newBuilder()
              .setParent(parent)
              .build();

      int count = 0;
      for (ServingConfig servingConfig : client.listServingConfigs(request).iterateAll()) {
        count++;
        System.out.println("Serving config name: " + servingConfig.getName());
        System.out.println("Serving config display name: " + servingConfig.getDisplayName());
      }
      System.out.println("Total serving configs listed: " + count);
    }
  }
}
// [END discoveryengine_v1alpha_servingconfigservice_servingconfigs_list]