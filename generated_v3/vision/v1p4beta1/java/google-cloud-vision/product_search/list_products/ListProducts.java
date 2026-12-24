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

package com.google.cloud.vision.v1p4beta1;

// [START vision_v1p4beta1_productsearch_products_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vision.v1p4beta1.LocationName;
import com.google.cloud.vision.v1p4beta1.Product;
import com.google.cloud.vision.v1p4beta1.ProductSearchClient;
import java.io.IOException;

public class ListProducts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listProducts(projectId, locationId);
  }

  public static void listProducts(String projectId, String locationId) throws Exception {
    try (ProductSearchClient client = ProductSearchClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      for (Product product : client.listProducts(parent).iterateAll()) {
        System.out.println("Product name: " + product.getName());
        System.out.println("Product display name: " + product.getDisplayName());
        System.out.println("Product category: " + product.getProductCategory());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListProducts request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vision_v1p4beta1_productsearch_products_list]