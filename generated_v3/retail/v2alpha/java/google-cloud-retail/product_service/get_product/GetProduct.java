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

// [START retail_v2alpha_productservice_product_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.GetProductRequest;
import com.google.cloud.retail.v2alpha.Product;
import com.google.cloud.retail.v2alpha.ProductName;
import com.google.cloud.retail.v2alpha.ProductServiceClient;
import java.io.IOException;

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
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String name =
          ProductName.of(projectId, locationId, catalogId, branchId, productId).toString();

      GetProductRequest request = GetProductRequest.newBuilder().setName(name).build();

      Product response = client.getProduct(request);

      System.out.println("Product retrieved: " + response.getName());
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
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create ProductServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2alpha_productservice_product_get]