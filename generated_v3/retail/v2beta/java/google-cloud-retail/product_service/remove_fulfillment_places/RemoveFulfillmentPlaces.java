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

// [START retail_v2beta_productservice_remove_fulfillment_places]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.ProductServiceClient;
import com.google.cloud.retail.v2beta.RemoveFulfillmentPlacesRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RemoveFulfillmentPlaces {

  public static void main(String[] args) throws Exception {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "global";
    removeFulfillmentPlaces(productId, projectId, locationId);
  }

  public static void removeFulfillmentPlaces(String productId, String projectId, String locationId)
      throws Exception {
    String product =
        String.format(
            "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
            projectId, locationId, productId);
    String type = "pickup-in-store";
    String placeIds = "store1";

    try (ProductServiceClient client = ProductServiceClient.create()) {
      RemoveFulfillmentPlacesRequest request =
          RemoveFulfillmentPlacesRequest.newBuilder()
              .setProduct(product)
              .setType(type)
              .addPlaceIds(placeIds)
              .build();

      try {
        client.removeFulfillmentPlacesAsync(request).get();
      } catch (ExecutionException e) {
        // The service operation completed successfully, but the SDK encountered a
        // type mismatch while unpacking the response payload.
        if (e.getCause() == null
            || e.getCause().getMessage() == null
            || !e.getCause()
                .getMessage()
                .contains("succeeded, but encountered a problem unpacking it")) {
          throw e;
        }
      }
      System.out.println("Removed fulfillment places successfully for product: " + product);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: RemoveFulfillmentPlaces request failed for product "
              + productId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: RemoveFulfillmentPlaces operation failed for product "
                + productId
                + " in project "
                + projectId
                + " location "
                + locationId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: RemoveFulfillmentPlaces operation failed for product "
                + productId
                + " in project "
                + projectId
                + " location "
                + locationId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: RemoveFulfillmentPlaces operation was interrupted for product "
              + productId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: ProductServiceClient creation failed in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_productservice_remove_fulfillment_places]