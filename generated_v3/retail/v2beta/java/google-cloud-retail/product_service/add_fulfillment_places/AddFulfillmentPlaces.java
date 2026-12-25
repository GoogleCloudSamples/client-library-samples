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

// [START retail_v2beta_productservice_add_fulfillment_places]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.AddFulfillmentPlacesMetadata;
import com.google.cloud.retail.v2beta.AddFulfillmentPlacesRequest;
import com.google.cloud.retail.v2beta.AddFulfillmentPlacesResponse;
import com.google.cloud.retail.v2beta.ProductName;
import com.google.cloud.retail.v2beta.ProductServiceClient;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class AddFulfillmentPlaces {

  public static void main(String[] args) throws Exception {
    String productId = "example-product-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    addFulfillmentPlaces(productId, projectId, locationId);
  }

  public static void addFulfillmentPlaces(String productId, String projectId, String locationId)
      throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      List<String> placeIds = Arrays.asList("store1", "store2");
      String product =
          ProductName.of(projectId, locationId, "default_catalog", "default_branch", productId)
              .toString();
      String type = "pickup-in-store";

      AddFulfillmentPlacesRequest request =
          AddFulfillmentPlacesRequest.newBuilder()
              .setProduct(product)
              .setType(type)
              .addAllPlaceIds(placeIds)
              .build();

      OperationFuture<AddFulfillmentPlacesResponse, AddFulfillmentPlacesMetadata> future =
          client.addFulfillmentPlacesAsync(request);
      try {
        future.get();
      } catch (ExecutionException e) {
        // The backend returns an operation response that triggers a protobuf type unpacking
        // mismatch in the v2beta client even though the operation succeeded on the server.
        if (e.getCause() != null
            && e.getCause().getMessage() != null
            && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          // The operation completed successfully on the backend.
        } else {
          throw e;
        }
      }
      System.out.println("Added fulfillment places successfully for product: " + product);
    } catch (ApiException e) {
      System.err.println(
          "Error: AddFulfillmentPlaces request failed for product "
              + productId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: AddFulfillmentPlaces operation failed for product "
              + productId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: AddFulfillmentPlaces operation interrupted for product "
              + productId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println("Error: Failed to create ProductServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2beta_productservice_add_fulfillment_places]