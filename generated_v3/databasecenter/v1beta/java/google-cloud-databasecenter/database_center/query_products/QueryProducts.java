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

package com.google.cloud.databasecenter.v1beta;

// [START databasecenter_v1beta_databasecenter_query_products]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.databasecenter.v1beta.DatabaseCenterClient;
import com.google.cloud.databasecenter.v1beta.Product;
import com.google.cloud.databasecenter.v1beta.QueryProductsRequest;
import java.io.IOException;

public class QueryProducts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    queryProducts(projectId);
  }

  public static void queryProducts(String projectId) throws Exception {
    try (DatabaseCenterClient client = DatabaseCenterClient.create()) {
      String parent = String.format("projects/%s", projectId);
      QueryProductsRequest request =
          QueryProductsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Product product : client.queryProducts(request).iterateAll()) {
        System.out.println("Product: " + product.getType());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: QueryProducts request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END databasecenter_v1beta_databasecenter_query_products]