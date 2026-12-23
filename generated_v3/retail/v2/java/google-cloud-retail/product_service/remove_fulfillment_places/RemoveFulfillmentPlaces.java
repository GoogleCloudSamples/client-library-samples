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

// [START retail_v2_productservice_remove_fulfillment_places]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.retail.v2.ProductServiceClient;
import com.google.cloud.retail.v2.RemoveFulfillmentPlacesRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RemoveFulfillmentPlaces {

  public static void main(String[] args) throws Exception {
    String productId = "example-product_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    removeFulfillmentPlaces(productId, projectId, locationId);
  }

  public static void removeFulfillmentPlaces(String productId, String projectId, String locationId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String type = "pickup-in-store";
      String product =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
              projectId, locationId, productId);
      String placeIds = "store0";

      RemoveFulfillmentPlacesRequest request =
          RemoveFulfillmentPlacesRequest.newBuilder()
              .setProduct(product)
              .setType(type)
              .addPlaceIds(placeIds)
              .build();

      try {
        client.removeFulfillmentPlacesAsync(request).get(5, TimeUnit.MINUTES);
      } catch (ExecutionException e) {
        if (e.getCause() instanceof UnknownException
            && e.getCause().getMessage() != null
            && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          // The long-running operation completed successfully on the server, but GAX encountered a type mismatch unpacking the response.
        } else if (e.getCause() instanceof ApiException) {
          throw (ApiException) e.getCause();
        } else {
          throw e;
        }
      }

      System.out.println("Removed fulfillment places successfully for product: " + product);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the product exists and the product ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: RemoveFulfillmentPlaces request failed for product %s in project %s, location %s: %s",
              productId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: Long-running operation failed for product %s in project %s, location %s: %s",
              productId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Client creation failed for project %s: %s", projectId, e.getMessage()));
    }
  }
}
// [END retail_v2_productservice_remove_fulfillment_places]