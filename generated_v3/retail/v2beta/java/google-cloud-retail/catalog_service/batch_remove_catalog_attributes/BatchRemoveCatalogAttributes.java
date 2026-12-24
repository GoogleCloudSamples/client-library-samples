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

// [START retail_v2beta_catalogservice_batch_remove_catalog_attributes]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.AttributesConfigName;
import com.google.cloud.retail.v2beta.BatchRemoveCatalogAttributesRequest;
import com.google.cloud.retail.v2beta.BatchRemoveCatalogAttributesResponse;
import com.google.cloud.retail.v2beta.CatalogServiceClient;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class BatchRemoveCatalogAttributes {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String projectId = "example-project-id";
    batchRemoveCatalogAttributes(locationId, catalogId, projectId);
  }

  public static void batchRemoveCatalogAttributes(
      String locationId, String catalogId, String projectId) throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String attributesConfig =
          AttributesConfigName.of(projectId, locationId, catalogId).toString();
      List<String> attributeKeys = Arrays.asList("brand", "color");

      BatchRemoveCatalogAttributesRequest request =
          BatchRemoveCatalogAttributesRequest.newBuilder()
              .setAttributesConfig(attributesConfig)
              .addAllAttributeKeys(attributeKeys)
              .build();

      BatchRemoveCatalogAttributesResponse response = client.batchRemoveCatalogAttributes(request);
      System.out.println("Deleted catalog attributes: " + response.getDeletedCatalogAttributesList());
      System.out.println("Reset catalog attributes: " + response.getResetCatalogAttributesList());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog and attributes configuration exist and the IDs are"
              + " correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchRemoveCatalogAttributes request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CatalogServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_catalogservice_batch_remove_catalog_attributes]