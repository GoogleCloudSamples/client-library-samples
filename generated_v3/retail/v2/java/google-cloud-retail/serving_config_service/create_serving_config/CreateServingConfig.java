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

// [START retail_v2_servingconfigservice_servingconfig_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.CreateServingConfigRequest;
import com.google.cloud.retail.v2.ServingConfig;
import com.google.cloud.retail.v2.ServingConfigServiceClient;
import com.google.cloud.retail.v2.SolutionType;
import java.io.IOException;

public class CreateServingConfig {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String servingConfigId = "example-serving_config_id";
    String projectId = "example-project_id";
    createServingConfig(locationId, catalogId, servingConfigId, projectId);
  }

  public static void createServingConfig(
      String locationId, String catalogId, String servingConfigId, String projectId)
      throws Exception {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();
      ServingConfig servingConfig =
          ServingConfig.newBuilder()
              .setDisplayName("Default Search Serving Config")
              .addSolutionTypes(SolutionType.SOLUTION_TYPE_SEARCH)
              .build();

      CreateServingConfigRequest request =
          CreateServingConfigRequest.newBuilder()
              .setParent(parent)
              .setServingConfig(servingConfig)
              .setServingConfigId(servingConfigId)
              .build();

      ServingConfig createdServingConfig = client.createServingConfig(request);
      System.out.println("Created serving config: " + createdServingConfig.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the serving config ID is unique and does not already exist: "
              + e.getMessage());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Verify that the parent catalog exists and the project ID, location, and catalog"
              + " ID are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateServingConfig request failed for serving config "
              + servingConfigId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ", catalog "
              + catalogId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize ServingConfigServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2_servingconfigservice_servingconfig_create]