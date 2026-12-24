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

// [START retail_v2alpha_catalogservice_completionconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.CatalogServiceClient;
import com.google.cloud.retail.v2alpha.CompletionConfig;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateCompletionConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    updateCompletionConfig(projectId, locationId, catalogId);
  }

  public static void updateCompletionConfig(
      String projectId, String locationId, String catalogId) throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      CompletionConfig completionConfig =
          CompletionConfig.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/catalogs/%s/completionConfig",
                      projectId, locationId, catalogId))
              .setMinPrefixLength(5)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("min_prefix_length").build();

      CompletionConfig response = client.updateCompletionConfig(completionConfig, updateMask);
      System.out.println("Updated completion config: " + response.getName());
      System.out.println("Min prefix length: " + response.getMinPrefixLength());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateCompletionConfig request failed for catalog "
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
// [END retail_v2alpha_catalogservice_completionconfig_update]