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

// [START retail_v2beta_productservice_remove_local_inventories]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.retail.v2beta.ProductServiceClient;
import com.google.cloud.retail.v2beta.RemoveLocalInventoriesRequest;
import com.google.cloud.retail.v2beta.RemoveLocalInventoriesResponse;
import java.util.concurrent.ExecutionException;

public class RemoveLocalInventories {

  public static void main(String[] args) throws Exception {
    String productId = "example-product_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    removeLocalInventories(productId, projectId, locationId);
  }

  public static void removeLocalInventories(
      String productId, String projectId, String locationId) throws Exception {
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
        RemoveLocalInventoriesResponse response = client.removeLocalInventoriesAsync(request).get();
        System.out.println("Removed local inventories: " + response);
      } catch (ExecutionException e) {
        Throwable cause = e.getCause();
        // Retail API LROs may complete successfully on the backend while encountering a protobuf
        // unpacking mismatch in the client SDK.
        if (cause instanceof UnknownException
            && cause.getMessage() != null
            && cause.getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          System.out.println("Removed local inventories successfully for product: " + productId);
        } else {
          throw e;
        }
      }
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
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: RemoveLocalInventories operation interrupted for product "
              + productId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: RemoveLocalInventories operation execution failed for product "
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
// [END retail_v2beta_productservice_remove_local_inventories]