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

// [START retail_v2beta_productservice_purge_products]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.BranchName;
import com.google.cloud.retail.v2beta.ProductServiceClient;
import com.google.cloud.retail.v2beta.PurgeProductsRequest;
import com.google.cloud.retail.v2beta.PurgeProductsResponse;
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
      // Set filter to specify which products to delete ('*' deletes all products in the branch)
      String filter = "*";
      String parent = BranchName.of(projectId, locationId, catalogId, branchId).toString();
      // Set force to true to execute the purge; false performs a dry run
      boolean force = true;

      PurgeProductsRequest request =
          PurgeProductsRequest.newBuilder()
              .setParent(parent)
              .setFilter(filter)
              .setForce(force)
              .build();

      // PurgeProducts is a long-running operation; block until completion
      PurgeProductsResponse response = client.purgeProductsAsync(request).get();
      System.out.println("Purged products count: " + response.getPurgeCount());
    } catch (ApiException e) {
      System.err.println(
          "Error: PurgeProducts request failed for branch "
              + branchId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: PurgeProducts operation interrupted for branch "
              + branchId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: PurgeProducts operation failed for branch "
              + branchId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Client creation failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END retail_v2beta_productservice_purge_products]