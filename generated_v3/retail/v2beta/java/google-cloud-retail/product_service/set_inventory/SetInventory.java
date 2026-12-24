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

// [START retail_v2beta_productservice_set_inventory]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.Product;
import com.google.cloud.retail.v2beta.ProductName;
import com.google.cloud.retail.v2beta.ProductServiceClient;
import com.google.cloud.retail.v2beta.SetInventoryRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class SetInventory {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    String branchId = "default_branch";
    String productId = "example-product-id";
    setInventory(projectId, locationId, catalogId, branchId, productId);
  }

  public static void setInventory(
      String projectId,
      String locationId,
      String catalogId,
      String branchId,
      String productId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      Product inventory =
          Product.newBuilder()
              .setName(
                  ProductName.of(projectId, locationId, catalogId, branchId, productId).toString())
              .setAvailability(Product.Availability.IN_STOCK)
              .build();
      FieldMask setMask = FieldMask.newBuilder().addPaths("availability").build();

      SetInventoryRequest request =
          SetInventoryRequest.newBuilder()
              .setInventory(inventory)
              .setSetMask(setMask)
              .build();

      // SetInventory is a long-running operation; wait for it to complete.
      try {
        client.setInventoryAsync(request).get();
      } catch (ExecutionException e) {
        // Retail service operations can return a response type URL from another API version (for example, v2 instead of v2beta),
        // which causes GAX unpacking to fail even when the operation succeeds on the server.
        String message = e.getCause() != null ? e.getCause().getMessage() : e.getMessage();
        if (message == null
            || !message.contains("succeeded, but encountered a problem unpacking it")) {
          throw e;
        }
      }
      System.out.println("Set inventory successfully for product: " + inventory.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: SetInventory request failed for product "
              + productId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: SetInventory operation failed for product "
              + productId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: SetInventory operation interrupted for product "
              + productId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ProductServiceClient in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_productservice_set_inventory]