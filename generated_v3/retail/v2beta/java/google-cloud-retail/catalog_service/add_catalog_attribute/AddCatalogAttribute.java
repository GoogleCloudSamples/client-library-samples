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

// [START retail_v2beta_catalogservice_add_catalog_attribute]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.AddCatalogAttributeRequest;
import com.google.cloud.retail.v2beta.AttributesConfig;
import com.google.cloud.retail.v2beta.CatalogAttribute;
import com.google.cloud.retail.v2beta.CatalogServiceClient;
import java.io.IOException;

public class AddCatalogAttribute {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String projectId = "example-project-id";
    addCatalogAttribute(locationId, catalogId, projectId);
  }

  public static void addCatalogAttribute(
      String locationId, String catalogId, String projectId) throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String attributesConfig =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/attributesConfig",
              projectId, locationId, catalogId);

      CatalogAttribute catalogAttribute =
          CatalogAttribute.newBuilder()
              .setKey("attributes.custom_attribute")
              .setIndexableOption(CatalogAttribute.IndexableOption.INDEXABLE_ENABLED)
              .setDynamicFacetableOption(
                  CatalogAttribute.DynamicFacetableOption.DYNAMIC_FACETABLE_ENABLED)
              .setSearchableOption(CatalogAttribute.SearchableOption.SEARCHABLE_ENABLED)
              .build();

      AddCatalogAttributeRequest request =
          AddCatalogAttributeRequest.newBuilder()
              .setAttributesConfig(attributesConfig)
              .setCatalogAttribute(catalogAttribute)
              .build();

      try {
        AttributesConfig response = client.addCatalogAttribute(request);
        System.out.println("Added catalog attribute to: " + response.getName());
      } catch (ApiException e) {
        System.err.println(
            "Error: AddCatalogAttribute request failed for catalog "
                + catalogId
                + " in project "
                + projectId
                + ", location "
                + locationId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END retail_v2beta_catalogservice_add_catalog_attribute]