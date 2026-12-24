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

// [START retail_v2alpha_productservice_products_list]
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class ListProducts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listProducts(projectId, locationId);
  }

  public static void listProducts(String projectId, String locationId) throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/0",
              projectId, locationId);

      ListProductsRequest request = ListProductsRequest.newBuilder().setParent(parent).build();

      for (Product product : client.listProducts(request).iterateAll()) {
        System.out.printf("Product ID: %s, Title: %s%n", product.getId(), product.getTitle());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListProducts request failed for branch 0 in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_productservice_products_list]