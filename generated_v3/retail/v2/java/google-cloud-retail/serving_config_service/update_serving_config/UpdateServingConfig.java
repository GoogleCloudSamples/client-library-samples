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

package com.google.cloud.retail.v2;

// [START retail_v2_servingconfigservice_servingconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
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
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String servingConfigName =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/servingConfigs/%s",
              projectId, locationId, catalogId, servingConfigId);
      ServingConfig servingConfig =
          ServingConfig.newBuilder()
              .setName(servingConfigName)
              .setDisplayName("Updated Serving Config Display Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      ServingConfig response = client.updateServingConfig(servingConfig, updateMask);
      System.out.println("Updated serving config: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the serving config exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateServingConfig request failed for serving config %s in project %s"
                  + " (location: %s): %s",
              servingConfigId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END retail_v2_servingconfigservice_servingconfig_update]