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

// [START retail_v2alpha_productservice_remove_fulfillment_places]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.ProductServiceClient;
import com.google.cloud.retail.v2alpha.RemoveFulfillmentPlacesRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RemoveFulfillmentPlaces {

  public static void main(String[] args) throws Exception {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "global";
    removeFulfillmentPlaces(productId, projectId, locationId);
  }

  public static void removeFulfillmentPlaces(
      String productId, String projectId, String locationId) throws Exception {
    String product =
        String.format(
            "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
            projectId, locationId, productId);
    String type = "pickup-in-store";
    String placeIds = "store0";

    try (ProductServiceClient client = ProductServiceClient.create()) {
      RemoveFulfillmentPlacesRequest request =
          RemoveFulfillmentPlacesRequest.newBuilder()
              .setProduct(product)
              .setType(type)
              .addPlaceIds(placeIds)
              .build();

      // Block until the long-running operation completes
      client.removeFulfillmentPlacesAsync(request).get();
      System.out.printf("Removed fulfillment place %s from product: %s%n", placeIds, product);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the product exists and the product ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: RemoveFulfillmentPlaces request failed for product %s in project %s, location %s: %s",
              productId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: RemoveFulfillmentPlaces operation interrupted for product %s in project %s, location %s: %s",
              productId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      // The server operation succeeds, but GAX v2alpha may fail to unpack the v2 response payload
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the product exists and the product ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        if (apiException.getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          System.out.printf("Removed fulfillment place %s from product: %s%n", placeIds, product);
        } else {
          System.err.println(
              String.format(
                  "Error: RemoveFulfillmentPlaces request failed for product %s in project %s, location %s: %s",
                  productId, projectId, locationId, apiException.getMessage()));
        }
      } else {
        System.err.println(
            String.format(
                "Error: RemoveFulfillmentPlaces operation execution failed for product %s in project %s, location %s: %s",
                productId, projectId, locationId, e.getMessage()));
      }
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create ProductServiceClient in project %s, location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_productservice_remove_fulfillment_places]