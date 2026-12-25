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

// [START retail_v2_catalogservice_catalog_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.Catalog;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.CatalogServiceClient;
import com.google.cloud.retail.v2.ProductLevelConfig;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateCatalog {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Retail API catalogs are typically located in 'global'
    String locationId = "global";
    // Retail projects default to 'default_catalog'
    String catalogId = "default_catalog";
    updateCatalog(projectId, locationId, catalogId);
  }

  public static void updateCatalog(String projectId, String locationId, String catalogId)
      throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      Catalog catalog =
          Catalog.newBuilder()
              .setName(CatalogName.of(projectId, locationId, catalogId).toString())
              .setProductLevelConfig(
                  ProductLevelConfig.newBuilder()
                      .setIngestionProductType("primary")
                      .setMerchantCenterProductIdField("offerId")
                      .build())
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("product_level_config").build();

      Catalog updatedCatalog = client.updateCatalog(catalog, updateMask);
      System.out.println("Updated catalog: " + updatedCatalog.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateCatalog request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_catalogservice_catalog_update]