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

// [START retail_v2beta_servingconfigservice_servingconfigs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.CatalogName;
import com.google.cloud.retail.v2beta.ListServingConfigsRequest;
import com.google.cloud.retail.v2beta.ServingConfig;
import com.google.cloud.retail.v2beta.ServingConfigServiceClient;
import java.io.IOException;

public class ListServingConfigs {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String projectId = "example-project-id";
    listServingConfigs(locationId, catalogId, projectId);
  }

  public static void listServingConfigs(String locationId, String catalogId, String projectId)
      throws Exception {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();

      ListServingConfigsRequest request =
          ListServingConfigsRequest.newBuilder().setParent(parent).build();

      for (ServingConfig servingConfig : client.listServingConfigs(request).iterateAll()) {
        System.out.println("Serving config name: " + servingConfig.getName());
        System.out.println("Display name: " + servingConfig.getDisplayName());
        System.out.println("Model ID: " + servingConfig.getModelId());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListServingConfigs request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ServingConfigServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_servingconfigservice_servingconfigs_list]