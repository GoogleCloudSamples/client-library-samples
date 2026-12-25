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

// [START retail_v2alpha_productservice_product_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.BranchName;
import com.google.cloud.retail.v2alpha.CreateProductRequest;
import com.google.cloud.retail.v2alpha.PriceInfo;
import com.google.cloud.retail.v2alpha.Product;
import com.google.cloud.retail.v2alpha.ProductServiceClient;

public class CreateProduct {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String productId = "example-product-id";
    String locationId = "global";
    createProduct(projectId, productId, locationId);
  }

  public static void createProduct(String projectId, String productId, String locationId)
      throws Exception {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (ProductServiceClient client = ProductServiceClient.create()) {
      // Build the branch resource path where the product resides.
      String parent =
          BranchName.of(projectId, locationId, "default_catalog", "default_branch").toString();

      PriceInfo priceInfo =
          PriceInfo.newBuilder()
              .setCurrencyCode("USD")
              .setPrice(29.99f)
              .setOriginalPrice(39.99f)
              .build();

      // Configure the product metadata and pricing.
      Product product =
          Product.newBuilder()
              .setTitle("Example Product")
              .setType(Product.Type.PRIMARY)
              .addCategories("Apparel > Shoes")
              .setDescription("Product description for catalog integration.")
              .setPriceInfo(priceInfo)
              .build();

      CreateProductRequest request =
          CreateProductRequest.newBuilder()
              .setParent(parent)
              .setProduct(product)
              .setProductId(productId)
              .build();

      Product response = client.createProduct(request);
      System.out.println("Created product: " + response.getName());
      System.out.println("Title: " + response.getTitle());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the product ID is unique before creating it: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateProduct request failed for product "
              + productId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_productservice_product_create]