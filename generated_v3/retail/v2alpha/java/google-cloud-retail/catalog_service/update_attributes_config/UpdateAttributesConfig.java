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

// [START retail_v2alpha_catalogservice_attributesconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.AttributesConfig;
import com.google.cloud.retail.v2alpha.CatalogAttribute;
import com.google.cloud.retail.v2alpha.CatalogServiceClient;
import com.google.cloud.retail.v2alpha.UpdateAttributesConfigRequest;
import com.google.protobuf.FieldMask;

public class UpdateAttributesConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    updateAttributesConfig(projectId, locationId, catalogId);
  }

  public static void updateAttributesConfig(
      String projectId, String locationId, String catalogId) throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      CatalogAttribute catalogAttribute =
          CatalogAttribute.newBuilder()
              .setKey("attributes.demo_attribute")
              .setIndexableOption(CatalogAttribute.IndexableOption.INDEXABLE_ENABLED)
              .setSearchableOption(CatalogAttribute.SearchableOption.SEARCHABLE_ENABLED)
              .setDynamicFacetableOption(
                  CatalogAttribute.DynamicFacetableOption.DYNAMIC_FACETABLE_ENABLED)
              .build();

      String attributesConfigName =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/attributesConfig",
              projectId, locationId, catalogId);

      AttributesConfig attributesConfig =
          AttributesConfig.newBuilder()
              .setName(attributesConfigName)
              .putCatalogAttributes("attributes.demo_attribute", catalogAttribute)
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("catalog_attributes").build();

      UpdateAttributesConfigRequest request =
          UpdateAttributesConfigRequest.newBuilder()
              .setAttributesConfig(attributesConfig)
              .setUpdateMask(updateMask)
              .build();

      AttributesConfig response = client.updateAttributesConfig(request);
      System.out.println("Updated attributes config: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateAttributesConfig request failed for catalog %s at location %s in project %s: %s",
              catalogId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_catalogservice_attributesconfig_update]