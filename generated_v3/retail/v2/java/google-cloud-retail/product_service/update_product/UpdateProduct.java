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

// [START retail_v2_productservice_product_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.Product;
import com.google.cloud.retail.v2.ProductName;
import com.google.cloud.retail.v2.ProductServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateProduct {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String branchId = "example-branch_id";
    String productId = "example-product_id";
    updateProduct(projectId, locationId, catalogId, branchId, productId);
  }

  public static void updateProduct(
      String projectId, String locationId, String catalogId, String branchId, String productId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      Product product =
          Product.newBuilder()
              .setName(
                  ProductName.of(projectId, locationId, catalogId, branchId, productId).toString())
              .setTitle("Updated Product Title")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("title").build();

      Product updatedProduct = client.updateProduct(product, updateMask);
      System.out.println("Updated product name: " + updatedProduct.getName());
      System.out.println("Updated product title: " + updatedProduct.getTitle());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateProduct request failed for product "
              + productId
              + " in branch "
              + branchId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_productservice_product_update]