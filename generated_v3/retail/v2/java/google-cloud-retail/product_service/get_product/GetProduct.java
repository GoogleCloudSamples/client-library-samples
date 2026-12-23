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

// [START retail_v2_productservice_product_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.GetProductRequest;
import com.google.cloud.retail.v2.Product;
import com.google.cloud.retail.v2.ProductName;
import com.google.cloud.retail.v2.ProductServiceClient;

public class GetProduct {

  public static void main(String[] args) throws Exception {
    String productId = "example-product_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String branchId = "example-branch_id";
    getProduct(productId, projectId, locationId, catalogId, branchId);
  }

  public static void getProduct(
      String productId, String projectId, String locationId, String catalogId, String branchId)
      throws Exception {
    // Initialize the Retail ProductServiceClient using Application Default Credentials
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String name =
          ProductName.of(projectId, locationId, catalogId, branchId, productId).toString();

      GetProductRequest request = GetProductRequest.newBuilder().setName(name).build();

      Product response = client.getProduct(request);
      System.out.println("Retrieved product: " + response.getName());
      System.out.println("Product title: " + response.getTitle());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the product exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetProduct request failed for product "
              + productId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_productservice_product_get]