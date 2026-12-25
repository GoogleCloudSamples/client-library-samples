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

// [START retail_v2_catalogservice_attributesconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.AttributesConfig;
import com.google.cloud.retail.v2.AttributesConfigName;
import com.google.cloud.retail.v2.CatalogServiceClient;
import com.google.cloud.retail.v2.GetAttributesConfigRequest;
import java.io.IOException;

public class GetAttributesConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    getAttributesConfig(locationId, catalogId, projectId);
  }

  public static void getAttributesConfig(
      String locationId, String catalogId, String projectId) throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String name = AttributesConfigName.of(projectId, locationId, catalogId).toString();
      GetAttributesConfigRequest request =
          GetAttributesConfigRequest.newBuilder().setName(name).build();

      AttributesConfig response = client.getAttributesConfig(request);
      System.out.println("Retrieved attributes config: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetAttributesConfig request failed for catalog "
              + catalogId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_catalogservice_attributesconfig_get]