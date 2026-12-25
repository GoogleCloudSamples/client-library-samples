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

// [START retail_v2_catalogservice_replace_catalog_attribute]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.AttributesConfig;
import com.google.cloud.retail.v2.CatalogAttribute;
import com.google.cloud.retail.v2.CatalogServiceClient;
import com.google.cloud.retail.v2.ReplaceCatalogAttributeRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class ReplaceCatalogAttribute {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    replaceCatalogAttribute(locationId, catalogId, projectId);
  }

  public static void replaceCatalogAttribute(String locationId, String catalogId, String projectId)
      throws IOException {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String attributesConfig =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/attributesConfig",
              projectId, locationId, catalogId);

      CatalogAttribute catalogAttribute =
          CatalogAttribute.newBuilder()
              .setKey("brands")
              .setRetrievableOption(CatalogAttribute.RetrievableOption.RETRIEVABLE_ENABLED)
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("retrievable_option").build();

      ReplaceCatalogAttributeRequest request =
          ReplaceCatalogAttributeRequest.newBuilder()
              .setAttributesConfig(attributesConfig)
              .setCatalogAttribute(catalogAttribute)
              .setUpdateMask(updateMask)
              .build();

      AttributesConfig response = client.replaceCatalogAttribute(request);
      System.out.println("Replaced catalog attribute in attributes config: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: ReplaceCatalogAttribute request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_catalogservice_replace_catalog_attribute]