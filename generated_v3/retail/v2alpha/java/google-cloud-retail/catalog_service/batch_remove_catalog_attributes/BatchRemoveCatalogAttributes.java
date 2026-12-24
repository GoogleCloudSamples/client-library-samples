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

// [START retail_v2alpha_catalogservice_batch_remove_catalog_attributes]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.BatchRemoveCatalogAttributesRequest;
import com.google.cloud.retail.v2alpha.BatchRemoveCatalogAttributesResponse;
import com.google.cloud.retail.v2alpha.CatalogServiceClient;
import java.io.IOException;

public class BatchRemoveCatalogAttributes {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    String attributeKeys = "example-attribute_keys";
    batchRemoveCatalogAttributes(locationId, catalogId, projectId, attributeKeys);
  }

  public static void batchRemoveCatalogAttributes(
      String locationId, String catalogId, String projectId, String attributeKeys)
      throws Exception {
    String attributesConfig =
        String.format(
            "projects/%s/locations/%s/catalogs/%s/attributesConfig",
            projectId, locationId, catalogId);

    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      BatchRemoveCatalogAttributesRequest request =
          BatchRemoveCatalogAttributesRequest.newBuilder()
              .setAttributesConfig(attributesConfig)
              .addAttributeKeys(attributeKeys)
              .build();

      BatchRemoveCatalogAttributesResponse response = client.batchRemoveCatalogAttributes(request);
      System.out.println(
          "Deleted catalog attributes: " + response.getDeletedCatalogAttributesList());
      System.out.println("Reset catalog attributes: " + response.getResetCatalogAttributesList());
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchRemoveCatalogAttributes request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_catalogservice_batch_remove_catalog_attributes]