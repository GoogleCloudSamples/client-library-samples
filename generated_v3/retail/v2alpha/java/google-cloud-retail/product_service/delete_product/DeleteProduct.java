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

// [START retail_v2alpha_productservice_product_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.ProductName;
import com.google.cloud.retail.v2alpha.ProductServiceClient;
import java.io.IOException;

public class DeleteProduct {

  public static void main(String[] args) throws Exception {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    String branchId = "default_branch";
    deleteProduct(productId, projectId, locationId, catalogId, branchId);
  }

  public static void deleteProduct(
      String productId, String projectId, String locationId, String catalogId, String branchId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String name =
          ProductName.of(projectId, locationId, catalogId, branchId, productId).toString();

      client.deleteProduct(name);
      System.out.println("Deleted product: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteProduct request failed for product %s in project %s and location %s: %s",
              productId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create ProductServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_productservice_product_delete]