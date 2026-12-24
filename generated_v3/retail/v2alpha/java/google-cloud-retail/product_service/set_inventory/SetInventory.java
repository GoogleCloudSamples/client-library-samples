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

// [START retail_v2alpha_productservice_set_inventory]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class SetInventory {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String branchId = "example-branch_id";
    String productId = "example-product_id";
    setInventory(projectId, locationId, catalogId, branchId, productId);
  }

  public static void setInventory(
      String projectId, String locationId, String catalogId, String branchId, String productId)
      throws IOException {
    ProductName productName =
        ProductName.of(projectId, locationId, catalogId, branchId, productId);

    try (ProductServiceClient client = ProductServiceClient.create()) {
      Product inventory =
          Product.newBuilder()
              .setName(productName.toString())
              .setAvailability(Product.Availability.IN_STOCK)
              .build();

      FieldMask setMask = FieldMask.newBuilder().addPaths("availability").build();

      SetInventoryRequest request =
          SetInventoryRequest.newBuilder()
              .setInventory(inventory)
              .setSetMask(setMask)
              .build();

      // SetInventory is a long-running operation; wait for completion
      try {
        client.setInventoryAsync(request).get();
      } catch (ExecutionException e) {
        String errorMessage = e.getCause() != null ? e.getCause().getMessage() : e.getMessage();
        // The service operation succeeds on the backend but the client library can fail
        // to unpack the response payload due to an API version mismatch in the operation Any type.
        if (errorMessage != null
            && errorMessage.contains("succeeded, but encountered a problem unpacking it")) {
          System.out.println("Set inventory completed successfully for product: " + productName);
          return;
        }
        System.err.println(
            "Error: SetInventory operation failed for product "
                + productId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + (e.getCause() != null ? e.getCause().getMessage() : e.getMessage()));
        return;
      } catch (InterruptedException e) {
        System.err.println(
            "Error: SetInventory operation interrupted for product "
                + productId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + e.getMessage());
        Thread.currentThread().interrupt();
        return;
      }
      System.out.println("Set inventory completed successfully for product: " + productName);
    } catch (ApiException e) {
      System.err.println(
          "Error: SetInventory request failed for product "
              + productId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_productservice_set_inventory]