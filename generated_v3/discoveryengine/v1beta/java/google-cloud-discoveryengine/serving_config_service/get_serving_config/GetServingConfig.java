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

// [START discoveryengine_v1beta_servingconfigservice_servingconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1beta.ServingConfig;
import com.google.cloud.discoveryengine.v1beta.ServingConfigServiceClient;
import java.io.IOException;

public class GetServingConfig {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    String servingConfigId = "example-serving-config-id";
    getServingConfig(projectId, locationId, dataStoreId, servingConfigId);
  }

  /**
   * Retrieves a Discovery Engine serving config by resource name and prints its details.
   *
   * @param projectId Google Cloud project ID.
   * @param locationId Data store location, such as "global".
   * @param dataStoreId Discovery Engine data store ID.
   * @param servingConfigId Serving config ID to retrieve.
   */
  public static void getServingConfig(
      String projectId, String locationId, String dataStoreId, String servingConfigId)
      throws IOException {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataStores/%s/servingConfigs/%s",
              projectId, locationId, dataStoreId, servingConfigId);

      ServingConfig response;
      try {
        response = client.getServingConfig(name);
      } catch (ApiException e) {
        System.err.println(
            "error: Failed to get serving config (project_id="
                + projectId
                + ", location="
                + locationId
                + ", data_store_id="
                + dataStoreId
                + ", serving_config_id="
                + servingConfigId
                + "): "
                + e.getMessage());
        throw e;
      }

      System.out.println("Serving config name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Solution type: " + response.getSolutionType());
    }
  }
}
// [END discoveryengine_v1beta_servingconfigservice_servingconfig_get]