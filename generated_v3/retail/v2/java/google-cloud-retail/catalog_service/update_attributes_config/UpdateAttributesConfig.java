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

// [START retail_v2_catalogservice_attributesconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.AttributesConfig;
import com.google.cloud.retail.v2.AttributesConfigName;
import com.google.cloud.retail.v2.CatalogAttribute;
import com.google.cloud.retail.v2.CatalogServiceClient;
import com.google.cloud.retail.v2.UpdateAttributesConfigRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateAttributesConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    updateAttributesConfig(projectId, locationId, catalogId);
  }

  public static void updateAttributesConfig(String projectId, String locationId, String catalogId)
      throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      CatalogAttribute catalogAttribute =
          CatalogAttribute.newBuilder()
              .setKey("attributes.custom_attr")
              .setIndexableOption(CatalogAttribute.IndexableOption.INDEXABLE_ENABLED)
              .setDynamicFacetableOption(
                  CatalogAttribute.DynamicFacetableOption.DYNAMIC_FACETABLE_ENABLED)
              .setSearchableOption(CatalogAttribute.SearchableOption.SEARCHABLE_ENABLED)
              .build();

      AttributesConfig attributesConfig =
          AttributesConfig.newBuilder()
              .setName(AttributesConfigName.of(projectId, locationId, catalogId).toString())
              .putCatalogAttributes("attributes.custom_attr", catalogAttribute)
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
          "Error: UpdateAttributesConfig request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CatalogServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2_catalogservice_attributesconfig_update]