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

// [START retail_v2alpha_catalogservice_remove_catalog_attribute]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.AttributesConfig;
import com.google.cloud.retail.v2alpha.AttributesConfigName;
import com.google.cloud.retail.v2alpha.CatalogServiceClient;
import com.google.cloud.retail.v2alpha.RemoveCatalogAttributeRequest;

public class RemoveCatalogAttribute {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    String key = "example-key";
    removeCatalogAttribute(locationId, catalogId, projectId, key);
  }

  public static void removeCatalogAttribute(
      String locationId, String catalogId, String projectId, String key) throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String attributesConfig =
          AttributesConfigName.of(projectId, locationId, catalogId).toString();

      RemoveCatalogAttributeRequest request =
          RemoveCatalogAttributeRequest.newBuilder()
              .setAttributesConfig(attributesConfig)
              .setKey(key)
              .build();

      AttributesConfig response = client.removeCatalogAttribute(request);
      System.out.println("Removed catalog attribute: " + key);
      System.out.println("Updated attributes config: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: RemoveCatalogAttribute request failed for key "
              + key
              + " in catalog "
              + catalogId
              + " (project: "
              + projectId
              + ", location: "
              + locationId
              + "): "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_catalogservice_remove_catalog_attribute]