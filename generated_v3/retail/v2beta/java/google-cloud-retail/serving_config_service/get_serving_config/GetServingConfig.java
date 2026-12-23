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

// [START retail_v2beta_servingconfigservice_servingconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.ServingConfig;
import com.google.cloud.retail.v2beta.ServingConfigServiceClient;
import java.io.IOException;

public class GetServingConfig {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String projectId = "example-project_id";
    String catalogId = "example-catalog_id";
    String servingConfigId = "example-serving_config_id";
    getServingConfig(locationId, projectId, catalogId, servingConfigId);
  }

  public static void getServingConfig(
      String locationId, String projectId, String catalogId, String servingConfigId)
      throws Exception {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/servingConfigs/%s",
              projectId, locationId, catalogId, servingConfigId);

      ServingConfig response = client.getServingConfig(name);

      System.out.println("Serving config name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Model ID: " + response.getModelId());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetServingConfig request failed for serving config %s in catalog %s, location"
                  + " %s, project %s: %s",
              servingConfigId, catalogId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2beta_servingconfigservice_servingconfig_get]