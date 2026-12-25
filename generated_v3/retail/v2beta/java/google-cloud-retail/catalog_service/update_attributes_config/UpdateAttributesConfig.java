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

// [START retail_v2beta_catalogservice_attributesconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.AttributesConfig;
import com.google.cloud.retail.v2beta.CatalogAttribute;
import com.google.cloud.retail.v2beta.CatalogServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateAttributesConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    updateAttributesConfig(projectId, locationId, catalogId);
  }

  public static void updateAttributesConfig(String projectId, String locationId, String catalogId)
      throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String attributesConfigPath =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/attributesConfig",
              projectId, locationId, catalogId);

      CatalogAttribute catalogAttribute =
          CatalogAttribute.newBuilder()
              .setKey("attributes.sample_attribute")
              .setIndexableOption(CatalogAttribute.IndexableOption.INDEXABLE_ENABLED)
              .setDynamicFacetableOption(
                  CatalogAttribute.DynamicFacetableOption.DYNAMIC_FACETABLE_ENABLED)
              .setSearchableOption(CatalogAttribute.SearchableOption.SEARCHABLE_ENABLED)
              .build();

      AttributesConfig attributesConfig =
          AttributesConfig.newBuilder()
              .setName(attributesConfigPath)
              .putCatalogAttributes("attributes.sample_attribute", catalogAttribute)
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("catalog_attributes").build();

      AttributesConfig response = client.updateAttributesConfig(attributesConfig, updateMask);
      System.out.println("Updated attributes config: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateAttributesConfig request failed for catalog "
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
// [END retail_v2beta_catalogservice_attributesconfig_update]