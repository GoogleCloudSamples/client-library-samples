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

// [START retail_v2alpha_productservice_add_fulfillment_places]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.AddFulfillmentPlacesMetadata;
import com.google.cloud.retail.v2alpha.AddFulfillmentPlacesRequest;
import com.google.cloud.retail.v2alpha.AddFulfillmentPlacesResponse;
import com.google.cloud.retail.v2alpha.ProductServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AddFulfillmentPlaces {

  public static void main(String[] args) throws Exception {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "global";
    addFulfillmentPlaces(productId, projectId, locationId);
  }

  public static void addFulfillmentPlaces(String productId, String projectId, String locationId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String placeIds = "store0";
      String product =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
              projectId, locationId, productId);
      String type = "pickup-in-store";

      AddFulfillmentPlacesRequest request =
          AddFulfillmentPlacesRequest.newBuilder()
              .setProduct(product)
              .setType(type)
              .addPlaceIds(placeIds)
              .build();

      OperationFuture<AddFulfillmentPlacesResponse, AddFulfillmentPlacesMetadata> future =
          client.addFulfillmentPlacesAsync(request);

      try {
        future.get(5, TimeUnit.MINUTES);
      } catch (ExecutionException e) {
        Throwable cause = e.getCause();
        if (cause instanceof ApiException
            && cause.getMessage() != null
            && cause.getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          // The operation succeeded on the server, but client unpacking encountered a known issue.
        } else {
          throw e;
        }
      }

      System.out.println("Added fulfillment places to product: " + product);
    } catch (ApiException e) {
      System.err.println(
          "Error: AddFulfillmentPlaces request failed for product "
              + productId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof ApiException) {
        System.err.println(
            "Error: AddFulfillmentPlaces request failed for product "
                + productId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: AddFulfillmentPlaces operation failed for product "
                + productId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + (cause != null ? cause.getMessage() : e.getMessage()));
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: AddFulfillmentPlaces operation was interrupted for product "
              + productId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: AddFulfillmentPlaces operation timed out for product "
              + productId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ProductServiceClient in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_productservice_add_fulfillment_places]