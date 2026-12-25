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

// [START retail_v2alpha_productservice_purge_products]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.BranchName;
import com.google.cloud.retail.v2alpha.ProductServiceClient;
import com.google.cloud.retail.v2alpha.PurgeProductsRequest;
import com.google.cloud.retail.v2alpha.PurgeProductsResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class PurgeProducts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String catalogId = "default_catalog";
    String locationId = "global";
    String branchId = "default_branch";
    purgeProducts(projectId, catalogId, locationId, branchId);
  }

  public static void purgeProducts(
      String projectId, String catalogId, String locationId, String branchId) throws Exception {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String parent = BranchName.of(projectId, locationId, catalogId, branchId).toString();
      String filter = "*";
      boolean force = true;

      PurgeProductsRequest request =
          PurgeProductsRequest.newBuilder()
              .setParent(parent)
              .setFilter(filter)
              .setForce(force)
              .build();

      PurgeProductsResponse response = client.purgeProductsAsync(request).get();
      System.out.printf("Purged %d products.%n", response.getPurgeCount());
    } catch (ApiException e) {
      System.err.println(
          "Error: PurgeProducts request failed for branch "
              + branchId
              + " in catalog "
              + catalogId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: PurgeProducts operation execution failed for branch "
              + branchId
              + " in catalog "
              + catalogId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println("Error: PurgeProducts operation was interrupted: " + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println("Error: Failed to create ProductServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2alpha_productservice_purge_products]