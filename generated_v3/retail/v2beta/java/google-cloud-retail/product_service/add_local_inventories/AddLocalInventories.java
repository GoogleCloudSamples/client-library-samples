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

// [START retail_v2beta_productservice_add_local_inventories]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.retail.v2beta.AddLocalInventoriesRequest;
import com.google.cloud.retail.v2beta.LocalInventory;
import com.google.cloud.retail.v2beta.PriceInfo;
import com.google.cloud.retail.v2beta.ProductServiceClient;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class AddLocalInventories {

  public static void main(String[] args) throws Exception {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "global";
    addLocalInventories(productId, projectId, locationId);
  }

  public static void addLocalInventories(String productId, String projectId, String locationId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String product =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
              projectId, locationId, productId);

      PriceInfo priceInfo =
          PriceInfo.newBuilder()
              .setCurrencyCode("USD")
              .setPrice(15.99f)
              .build();

      LocalInventory localInventory =
          LocalInventory.newBuilder()
              .setPlaceId("store1")
              .setPriceInfo(priceInfo)
              .addFulfillmentTypes("pickup-in-store")
              .build();

      List<LocalInventory> localInventories = Collections.singletonList(localInventory);

      AddLocalInventoriesRequest request =
          AddLocalInventoriesRequest.newBuilder()
              .setProduct(product)
              .addAllLocalInventories(localInventories)
              .build();

      // AddLocalInventories is a long-running operation; wait for it to complete.
      try {
        client.addLocalInventoriesAsync(request).get();
      } catch (ExecutionException e) {
        boolean isUnpackIssueOnSuccess =
            (e.getMessage() != null
                    && e.getMessage().contains("succeeded, but encountered a problem unpacking it"))
                || (e.getCause() instanceof UnknownException
                    && e.getCause().getMessage() != null
                    && e.getCause()
                        .getMessage()
                        .contains("succeeded, but encountered a problem unpacking it"));
        if (isUnpackIssueOnSuccess) {
          System.out.println("Successfully added local inventories for product: " + product);
          return;
        }
        throw e;
      }
      System.out.println("Successfully added local inventories for product: " + product);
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
    } catch (InterruptedException e) {
      System.err.println(
          "Error: AddLocalInventories operation was interrupted for product "
              + productId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: AddLocalInventories operation failed for product "
              + productId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: ProductServiceClient creation failed for product "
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
// [END retail_v2beta_productservice_add_local_inventories]