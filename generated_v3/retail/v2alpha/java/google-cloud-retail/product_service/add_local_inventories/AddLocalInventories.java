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

// [START retail_v2alpha_productservice_add_local_inventories]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.AddLocalInventoriesRequest;
import com.google.cloud.retail.v2alpha.CustomAttribute;
import com.google.cloud.retail.v2alpha.LocalInventory;
import com.google.cloud.retail.v2alpha.PriceInfo;
import com.google.cloud.retail.v2alpha.ProductServiceClient;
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
    String locationId = "global";
    addLocalInventories(productId, projectId, locationId);
  }

  public static void addLocalInventories(
      String productId, String projectId, String locationId) throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String product =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
              projectId, locationId, productId);

      List<LocalInventory> localInventories =
          Collections.singletonList(
              LocalInventory.newBuilder()
                  .setPlaceId("store1")
                  .setPriceInfo(
                      PriceInfo.newBuilder()
                          .setCurrencyCode("USD")
                          .setPrice(30.0f)
                          .build())
                  .addFulfillmentTypes("pickup-in-store")
                  .putAttributes(
                      "availability",
                      CustomAttribute.newBuilder().addText("IN_STOCK").build())
                  .build());

      AddLocalInventoriesRequest request =
          AddLocalInventoriesRequest.newBuilder()
              .setProduct(product)
              .addAllLocalInventories(localInventories)
              .build();

      try {
        client.addLocalInventoriesAsync(request).get(5, TimeUnit.MINUTES);
      } catch (ExecutionException e) {
        // Handle cases where the long-running operation succeeds on the server
        // but the SDK encounters a type mismatch when unpacking the response.
        if (e.getMessage() == null
            || !e.getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          throw e;
        }
      }

      System.out.println("Added local inventories successfully to product: " + product);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the product exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: AddLocalInventories request failed for product "
              + productId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the product exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        System.err.println(
            "Error: AddLocalInventories operation failed for product "
                + productId
                + " in project "
                + projectId
                + " at location "
                + locationId
                + ": "
                + apiException.getMessage());
      } else {
        System.err.println(
            "Error: AddLocalInventories operation failed for product "
                + productId
                + " in project "
                + projectId
                + " at location "
                + locationId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: AddLocalInventories operation was interrupted for product "
              + productId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: AddLocalInventories operation timed out for product "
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
// [END retail_v2alpha_productservice_add_local_inventories]