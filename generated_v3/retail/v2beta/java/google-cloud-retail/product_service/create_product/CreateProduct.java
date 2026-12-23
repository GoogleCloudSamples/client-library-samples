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

// [START retail_v2beta_productservice_product_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class CreateProduct {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String productId = "example-product-id";
    String locationId = "global";
    createProduct(projectId, productId, locationId);
  }

  public static void createProduct(String projectId, String productId, String locationId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch",
              projectId, locationId);

      Product product =
          Product.newBuilder()
              .setTitle("Sample Casual Cotton T-Shirt")
              .setType(Product.Type.PRIMARY)
              .setDescription("Comfortable 100% cotton crewneck t-shirt")
              .addCategories("Apparel > Shirts")
              .setLanguageCode("en-US")
              .build();

      CreateProductRequest request =
          CreateProductRequest.newBuilder()
              .setParent(parent)
              .setProduct(product)
              .setProductId(productId)
              .build();

      Product response = client.createProduct(request);
      System.out.println("Created product: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Specify a unique product ID or update the existing product: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateProduct request failed for product "
              + productId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize ProductServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2beta_productservice_product_create]