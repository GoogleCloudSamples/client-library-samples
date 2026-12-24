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

// [START retail_v2beta_catalogservice_set_default_branch]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.CatalogName;
import com.google.cloud.retail.v2beta.CatalogServiceClient;
import com.google.cloud.retail.v2beta.SetDefaultBranchRequest;

public class SetDefaultBranch {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String branchId = "example-branch_id";
    setDefaultBranch(projectId, locationId, catalogId, branchId);
  }

  public static void setDefaultBranch(
      String projectId, String locationId, String catalogId, String branchId) throws Exception {
    // Initialize client within try-with-resources to ensure proper resource cleanup
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      CatalogName catalogName = CatalogName.of(projectId, locationId, catalogId);

      SetDefaultBranchRequest request =
          SetDefaultBranchRequest.newBuilder()
              .setCatalog(catalogName.toString())
              .setBranchId(branchId)
              .build();

      client.setDefaultBranch(request);
      System.out.printf("Set default branch successfully to: %s%n", branchId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog and branch exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: SetDefaultBranch request failed for catalog "
              + catalogId
              + " and branch "
              + branchId
              + " in project "
              + projectId
              + " (location "
              + locationId
              + "): "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_catalogservice_set_default_branch]