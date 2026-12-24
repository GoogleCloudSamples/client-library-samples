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

// [START retail_v2_productservice_set_inventory]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.Product;
import com.google.cloud.retail.v2.ProductName;
import com.google.cloud.retail.v2.ProductServiceClient;
import com.google.cloud.retail.v2.SetInventoryRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class SetInventory {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String branchId = "example-branch-id";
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
    ProductName productName =
        ProductName.of(projectId, locationId, catalogId, branchId, productId);
    Product inventory =
        Product.newBuilder()
            .setName(productName.toString())
            .setAvailability(Product.Availability.IN_STOCK)
            .build();
    FieldMask setMask = FieldMask.newBuilder().addPaths("availability").build();

    try (ProductServiceClient client = ProductServiceClient.create()) {
      SetInventoryRequest request =
          SetInventoryRequest.newBuilder()
              .setInventory(inventory)
              .setSetMask(setMask)
              .build();

      // SetInventory is a long-running operation; wait for it to complete.
      client.setInventoryAsync(request).get();
      System.out.println("Set inventory completed successfully for product: " + inventory.getName());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException
          && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
        // The server-side operation succeeded, but GAX encountered a response type mismatch during unpacking.
        System.out.println("Set inventory completed successfully for product: " + inventory.getName());
      } else if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the product exists and the product ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: SetInventory request failed for product "
                + productId
                + " at location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: SetInventory operation failed for product "
                + productId
                + " at location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the product exists and the product ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: SetInventory request failed for product "
              + productId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: SetInventory operation was interrupted for product "
              + productId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ProductServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2_productservice_set_inventory]