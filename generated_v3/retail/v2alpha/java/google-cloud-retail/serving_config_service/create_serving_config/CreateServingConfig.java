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

// [START retail_v2alpha_servingconfigservice_servingconfig_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class CreateServingConfig {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String servingConfigId = "example-serving-config-id";
    String projectId = "example-project-id";
    createServingConfig(locationId, catalogId, servingConfigId, projectId);
  }

  public static void createServingConfig(
      String locationId, String catalogId, String servingConfigId, String projectId)
      throws Exception {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();
      ServingConfig servingConfig =
          ServingConfig.newBuilder()
              .setDisplayName("Sample Search Serving Config")
              .addSolutionTypes(SolutionType.SOLUTION_TYPE_SEARCH)
              .build();

      CreateServingConfigRequest request =
          CreateServingConfigRequest.newBuilder()
              .setParent(parent)
              .setServingConfig(servingConfig)
              .setServingConfigId(servingConfigId)
              .build();

      ServingConfig response = client.createServingConfig(request);
      System.out.println("Created serving config: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the serving config ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateServingConfig request failed for serving config "
              + servingConfigId
              + " in location "
              + locationId
              + " under project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize ServingConfigServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2alpha_servingconfigservice_servingconfig_create]