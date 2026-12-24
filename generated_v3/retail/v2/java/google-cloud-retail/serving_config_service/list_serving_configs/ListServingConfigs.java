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

// [START retail_v2_servingconfigservice_servingconfigs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.ListServingConfigsRequest;
import com.google.cloud.retail.v2.ServingConfig;
import com.google.cloud.retail.v2.ServingConfigServiceClient;

public class ListServingConfigs {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    listServingConfigs(locationId, catalogId, projectId);
  }

  public static void listServingConfigs(
      String locationId, String catalogId, String projectId) throws Exception {
    try (ServingConfigServiceClient client = ServingConfigServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();
      ListServingConfigsRequest request =
          ListServingConfigsRequest.newBuilder().setParent(parent).build();

      for (ServingConfig servingConfig : client.listServingConfigs(request).iterateAll()) {
        System.out.println("Serving config name: " + servingConfig.getName());
        System.out.println("Serving config display name: " + servingConfig.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListServingConfigs request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_servingconfigservice_servingconfigs_list]