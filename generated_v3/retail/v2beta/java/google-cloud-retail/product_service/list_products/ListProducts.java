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

// [START retail_v2beta_productservice_products_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.BranchName;
import com.google.cloud.retail.v2beta.ListProductsRequest;
import com.google.cloud.retail.v2beta.Product;
import com.google.cloud.retail.v2beta.ProductServiceClient;
import java.io.IOException;

public class ListProducts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String branchId = "example-branch-id";
    listProducts(projectId, locationId, catalogId, branchId);
  }

  public static void listProducts(
      String projectId, String locationId, String catalogId, String branchId) throws Exception {
    // Initialize client that will be closed at the end of the try-with-resources block.
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String parent = BranchName.of(projectId, locationId, catalogId, branchId).toString();

      ListProductsRequest request = ListProductsRequest.newBuilder().setParent(parent).build();

      for (Product product : client.listProducts(request).iterateAll()) {
        System.out.println("Product Name: " + product.getName());
        System.out.println("Product Title: " + product.getTitle());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListProducts request failed for branch "
              + branchId
              + " in project "
              + projectId
              + " (location: "
              + locationId
              + "): "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_productservice_products_list]