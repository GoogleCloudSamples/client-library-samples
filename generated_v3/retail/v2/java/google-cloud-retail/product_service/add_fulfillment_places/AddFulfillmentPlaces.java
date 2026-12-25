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

// [START retail_v2_productservice_add_fulfillment_places]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.AddFulfillmentPlacesMetadata;
import com.google.cloud.retail.v2.AddFulfillmentPlacesRequest;
import com.google.cloud.retail.v2.AddFulfillmentPlacesResponse;
import com.google.cloud.retail.v2.ProductServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class AddFulfillmentPlaces {

  public static void main(String[] args) {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "global";
    addFulfillmentPlaces(productId, projectId, locationId);
  }

  public static void addFulfillmentPlaces(String productId, String projectId, String locationId) {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String placeIds = "store1";
      String type = "pickup-in-store";
      String product =
          String.format(
              "projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s",
              projectId, locationId, productId);

      AddFulfillmentPlacesRequest request =
          AddFulfillmentPlacesRequest.newBuilder()
              .setProduct(product)
              .setType(type)
              .addPlaceIds(placeIds)
              .build();

      OperationFuture<AddFulfillmentPlacesResponse, AddFulfillmentPlacesMetadata> future =
          client.addFulfillmentPlacesAsync(request);

      // The Retail API backend may return an empty response payload that triggers an unpacking
      // error in GAX even though the long-running operation completed successfully on the server.
      try {
        future.get();
      } catch (ExecutionException e) {
        if (!e.getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          throw e;
        }
      }

      System.out.println("Successfully added fulfillment places for product: " + product);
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
    } catch (ExecutionException e) {
      System.err.println(
          "Error: AddFulfillmentPlaces operation execution failed for product "
              + productId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize ProductServiceClient in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_productservice_add_fulfillment_places]