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

// [START retail_v2beta_catalogservice_attributesconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.AttributesConfig;
import com.google.cloud.retail.v2beta.AttributesConfigName;
import com.google.cloud.retail.v2beta.CatalogServiceClient;
import com.google.cloud.retail.v2beta.GetAttributesConfigRequest;
import java.io.IOException;

public class GetAttributesConfig {

  public static void main(String[] args) throws Exception {
    // Provide your project, location, and catalog identifiers.
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String projectId = "example-project-id";
    getAttributesConfig(locationId, catalogId, projectId);
  }

  public static void getAttributesConfig(
      String locationId, String catalogId, String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String name = AttributesConfigName.of(projectId, locationId, catalogId).toString();

      GetAttributesConfigRequest request =
          GetAttributesConfigRequest.newBuilder().setName(name).build();

      AttributesConfig response = client.getAttributesConfig(request);
      System.out.println("Retrieved attributes config: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetAttributesConfig request failed for catalog %s in location %s, project %s: %s",
              catalogId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2beta_catalogservice_attributesconfig_get]