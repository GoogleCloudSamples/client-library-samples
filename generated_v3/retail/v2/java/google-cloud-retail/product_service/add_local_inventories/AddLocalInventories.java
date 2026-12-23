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

// [START retail_v2_productservice_add_local_inventories]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.AddLocalInventoriesRequest;
import com.google.cloud.retail.v2.LocalInventory;
import com.google.cloud.retail.v2.PriceInfo;
import com.google.cloud.retail.v2.ProductServiceClient;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AddLocalInventories {

  public static void main(String[] args) throws Exception {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    addLocalInventories(productId, projectId, locationId);
  }

  public static void addLocalInventories(String productId, String projectId, String locationId)
      throws Exception {
    String product =
        String.format(
            "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
            projectId, locationId, productId);

    PriceInfo priceInfo =
        PriceInfo.newBuilder()
            .setCurrencyCode("USD")
            .setPrice(19.99f)
            .build();

    LocalInventory localInventory =
        LocalInventory.newBuilder()
            .setPlaceId("store1")
            .setPriceInfo(priceInfo)
            .build();

    List<LocalInventory> localInventories = Collections.singletonList(localInventory);

    AddLocalInventoriesRequest request =
        AddLocalInventoriesRequest.newBuilder()
            .setProduct(product)
            .addAllLocalInventories(localInventories)
            .build();

    // Initialize client that sends requests. This client only needs to be created
    // once and can be reused for multiple requests.
    try (ProductServiceClient client = ProductServiceClient.create()) {
      try {
        client.addLocalInventoriesAsync(request).get(5, TimeUnit.MINUTES);
      } catch (ExecutionException e) {
        // The Retail backend returns an empty response for this long-running operation,
        // which can trigger an unpacking exception in the SDK even though the operation
        // succeeded on the server.
        if (e.getCause() != null
            && e.getCause().getMessage() != null
            && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          // Operation succeeded on the server.
        } else {
          throw e;
        }
      }

      System.out.println("Successfully added local inventories for product: " + product);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the product exists and the product ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: AddLocalInventories request failed for product %s in project %s (location: %s): %s",
              productId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the product exists and the product ID is correct: "
                + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: AddLocalInventories request failed for product %s in project %s (location: %s): %s",
                productId, projectId, locationId, cause.getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: AddLocalInventories operation failed for product %s in project %s (location: %s): %s",
                productId, projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: AddLocalInventories operation was interrupted for product %s in project %s (location: %s): %s",
              productId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          String.format(
              "Error: AddLocalInventories operation timed out for product %s in project %s (location: %s): %s",
              productId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create ProductServiceClient for project %s (location: %s): %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END retail_v2_productservice_add_local_inventories]