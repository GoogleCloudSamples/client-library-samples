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

// [START retail_v2_productservice_purge_products]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.ProductServiceClient;
import com.google.cloud.retail.v2.PurgeProductsRequest;
import com.google.cloud.retail.v2.PurgeProductsResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class PurgeProducts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String catalogId = "example-catalog_id";
    String locationId = "example-location_id";
    String branchId = "example-branch_id";
    purgeProducts(projectId, catalogId, locationId, branchId);
  }

  public static void purgeProducts(
      String projectId, String catalogId, String locationId, String branchId) throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/branches/%s",
              projectId, locationId, catalogId, branchId);
      String filter = "*";
      boolean force = true;

      PurgeProductsRequest request =
          PurgeProductsRequest.newBuilder()
              .setParent(parent)
              .setFilter(filter)
              .setForce(force)
              .build();

      // PurgeProducts is a long-running operation.
      PurgeProductsResponse response = client.purgeProductsAsync(request).get();
      System.out.println("Purge completed successfully. Purge count: " + response.getPurgeCount());
    } catch (ApiException e) {
      System.err.println(
          "Error: PurgeProducts request failed for branch "
              + branchId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: PurgeProducts operation failed during execution for branch "
              + branchId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: PurgeProducts operation interrupted for branch "
              + branchId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    }
  }
}
// [END retail_v2_productservice_purge_products]