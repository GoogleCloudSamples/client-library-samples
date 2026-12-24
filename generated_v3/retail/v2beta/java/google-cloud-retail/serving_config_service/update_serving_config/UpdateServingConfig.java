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

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_servingconfigservice_servingconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.ServingConfig;
import com.google.cloud.retail.v2beta.ServingConfigName;
import com.google.cloud.retail.v2beta.ServingConfigServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateServingConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String servingConfigId = "example-serving_config_id";
    updateServingConfig(projectId, locationId, catalogId, servingConfigId);
  }

  public static void updateServingConfig(
      String projectId, String locationId, String catalogId, String servingConfigId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      ServingConfig servingConfig =
          ServingConfig.newBuilder()
              .setName(
                  ServingConfigName.of(projectId, locationId, catalogId, servingConfigId).toString())
              .setDisplayName("Updated Serving Config")
              .build();

      // Specify which fields to update to avoid overwriting unmentioned fields
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      ServingConfig response = client.updateServingConfig(servingConfig, updateMask);
      System.out.println("Updated serving config: " + response.getName());
      System.out.println("Updated display name: " + response.getDisplayName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateServingConfig request failed for serving config "
              + servingConfigId
              + " in catalog "
              + catalogId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_servingconfigservice_servingconfig_update]