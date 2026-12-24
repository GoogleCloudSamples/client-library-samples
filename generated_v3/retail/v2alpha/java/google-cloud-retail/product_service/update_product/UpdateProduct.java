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

// [START retail_v2alpha_productservice_product_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.Product;
import com.google.cloud.retail.v2alpha.ProductName;
import com.google.cloud.retail.v2alpha.ProductServiceClient;
import com.google.cloud.retail.v2alpha.UpdateProductRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateProduct {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String branchId = "example-branch-id";
    String productId = "example-product-id";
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

      UpdateProductRequest request =
          UpdateProductRequest.newBuilder()
              .setProduct(product)
              .setUpdateMask(updateMask)
              .build();

      Product response = client.updateProduct(request);
      System.out.println("Updated product: " + response.getName());
      System.out.println("Product title: " + response.getTitle());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateProduct request failed for product "
              + productId
              + " in branch "
              + branchId
              + " of catalog "
              + catalogId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create client: " + e.getMessage());
    }
  }
}
// [END retail_v2alpha_productservice_product_update]