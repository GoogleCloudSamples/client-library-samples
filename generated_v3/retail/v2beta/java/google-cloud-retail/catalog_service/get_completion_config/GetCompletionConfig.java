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

// [START retail_v2beta_catalogservice_completionconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.CatalogServiceClient;
import com.google.cloud.retail.v2beta.CompletionConfig;
import com.google.cloud.retail.v2beta.GetCompletionConfigRequest;

public class GetCompletionConfig {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    getCompletionConfig(locationId, catalogId, projectId);
  }

  public static void getCompletionConfig(String locationId, String catalogId, String projectId)
      throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/completionConfig",
              projectId, locationId, catalogId);

      GetCompletionConfigRequest request =
          GetCompletionConfigRequest.newBuilder().setName(name).build();

      CompletionConfig completionConfig = client.getCompletionConfig(request);

      System.out.println("Completion config name: " + completionConfig.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog and completion config exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetCompletionConfig request failed for catalog "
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
// [END retail_v2beta_catalogservice_completionconfig_get]