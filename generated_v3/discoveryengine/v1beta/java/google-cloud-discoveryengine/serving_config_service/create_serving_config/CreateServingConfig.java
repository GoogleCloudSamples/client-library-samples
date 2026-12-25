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

// [START discoveryengine_v1beta_servingconfigservice_servingconfig_create]
import com.google.cloud.discoveryengine.v1beta.CreateServingConfigRequest;
import com.google.cloud.discoveryengine.v1beta.DataStoreName;
import com.google.cloud.discoveryengine.v1beta.ServingConfig;
import com.google.cloud.discoveryengine.v1beta.ServingConfigServiceClient;
import com.google.cloud.discoveryengine.v1beta.SolutionType;

public class CreateServingConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String servingConfigId = "example-serving-config-id";
    createServingConfig(projectId, locationId, dataStoreId, servingConfigId);
  }

  /** Creates a Discovery Engine ServingConfig in the specified DataStore. */
  public static void createServingConfig(
      String projectId, String locationId, String dataStoreId, String servingConfigId)
      throws Exception {
    // Initialize the client once for reuse across multiple requests.
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String parent =
          DataStoreName.ofProjectLocationDataStoreName(projectId, locationId, dataStoreId)
              .toString();

      ServingConfig servingConfig =
          ServingConfig.newBuilder()
              .setDisplayName("Example Serving Config")
              .setSolutionType(SolutionType.SOLUTION_TYPE_SEARCH)
              .build();

      CreateServingConfigRequest request =
          CreateServingConfigRequest.newBuilder()
              .setParent(parent)
              .setServingConfig(servingConfig)
              .setServingConfigId(servingConfigId)
              .build();

      ServingConfig response = client.createServingConfig(request);

      System.out.println("Created ServingConfig: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Create Time: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Solution Type: " + response.getSolutionType());
    }
  }
}
// [END discoveryengine_v1beta_servingconfigservice_servingconfig_create]