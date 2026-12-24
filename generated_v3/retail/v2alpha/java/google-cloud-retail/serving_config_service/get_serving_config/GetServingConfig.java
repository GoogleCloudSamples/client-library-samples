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

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_servingconfigservice_servingconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.GetServingConfigRequest;
import com.google.cloud.retail.v2alpha.ServingConfig;
import com.google.cloud.retail.v2alpha.ServingConfigName;
import com.google.cloud.retail.v2alpha.ServingConfigServiceClient;

public class GetServingConfig {

  public static void main(String[] args) throws Exception {
    // Specify 'global' as the location, as Retail Service configurations are typically defined in the global location.
    String locationId = "global";
    String projectId = "example-project-id";
    String catalogId = "default_catalog";
    String servingConfigId = "example-serving-config-id";
    getServingConfig(locationId, projectId, catalogId, servingConfigId);
  }

  public static void getServingConfig(
      String locationId, String projectId, String catalogId, String servingConfigId)
      throws Exception {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String name =
          ServingConfigName.of(projectId, locationId, catalogId, servingConfigId).toString();

      GetServingConfigRequest request =
          GetServingConfigRequest.newBuilder().setName(name).build();

      ServingConfig response = client.getServingConfig(request);

      System.out.println("Serving config retrieved: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Model ID: " + response.getModelId());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetServingConfig request failed for serving config "
              + servingConfigId
              + " in catalog "
              + catalogId
              + " (project "
              + projectId
              + ", location "
              + locationId
              + "): "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_servingconfigservice_servingconfig_get]