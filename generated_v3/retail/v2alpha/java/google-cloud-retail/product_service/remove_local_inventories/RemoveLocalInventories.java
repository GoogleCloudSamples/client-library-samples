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

// [START retail_v2alpha_productservice_remove_local_inventories]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.retail.v2alpha.ProductServiceClient;
import com.google.cloud.retail.v2alpha.RemoveLocalInventoriesRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RemoveLocalInventories {

  public static void main(String[] args) throws Exception {
    String productId = "example-product_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    removeLocalInventories(productId, projectId, locationId);
  }

  public static void removeLocalInventories(String productId, String projectId, String locationId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String product =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
              projectId, locationId, productId);
      String placeIds = "store1";

      RemoveLocalInventoriesRequest request =
          RemoveLocalInventoriesRequest.newBuilder()
              .setProduct(product)
              .addPlaceIds(placeIds)
              .build();

      // RemoveLocalInventories is a long-running operation; wait for it to complete.
      try {
        client.removeLocalInventoriesAsync(request).get();
      } catch (ExecutionException e) {
        // The Retail API backend may return a response payload that cannot be unpacked by
        // the v2alpha client despite the long-running operation succeeding on the server.
        if (e.getCause() instanceof UnknownException
            && e.getMessage() != null
            && e.getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          // Operation succeeded; proceed to confirm completion.
        } else {
          throw e;
        }
      }
      System.out.println("Removed local inventory from product: " + product);
    } catch (ApiException e) {
      System.err.println(
          "Error: RemoveLocalInventories request failed for product "
              + productId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: RemoveLocalInventories operation failed for product "
              + productId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: RemoveLocalInventories operation interrupted for product "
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
// [END retail_v2alpha_productservice_remove_local_inventories]