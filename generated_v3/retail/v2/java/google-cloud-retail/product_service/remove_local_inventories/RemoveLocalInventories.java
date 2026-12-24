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

// [START retail_v2_productservice_remove_local_inventories]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RemoveLocalInventories {

  public static void main(String[] args) throws Exception {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "global";
    removeLocalInventories(productId, projectId, locationId);
  }

  public static void removeLocalInventories(String productId, String projectId, String locationId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String placeIds = "example-place-id";
      String product =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
              projectId, locationId, productId);

      RemoveLocalInventoriesRequest request =
          RemoveLocalInventoriesRequest.newBuilder()
              .setProduct(product)
              .addPlaceIds(placeIds)
              .build();

      // RemoveLocalInventories is a long-running operation; wait for it to complete.
      try {
        client.removeLocalInventoriesAsync(request).get();
      } catch (ExecutionException e) {
        if (e.getCause() instanceof ApiException
            && e.getCause().getMessage() != null
            && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          // The operation completed successfully on the server, but the response payload is empty.
        } else if (e.getCause() instanceof ApiException) {
          throw (ApiException) e.getCause();
        } else {
          throw e;
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.err.println(
            "Error: Operation was interrupted for product "
                + productId
                + " at location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
        return;
      }

      System.out.println("Removed local inventories for product: " + product);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the product exists and the product ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: RemoveLocalInventories request failed for product "
              + productId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_productservice_remove_local_inventories]