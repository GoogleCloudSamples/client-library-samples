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

// [START retail_v2alpha_catalogservice_set_default_branch]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.CatalogName;
import com.google.cloud.retail.v2alpha.CatalogServiceClient;
import com.google.cloud.retail.v2alpha.SetDefaultBranchRequest;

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
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      CatalogName catalog = CatalogName.of(projectId, locationId, catalogId);

      // Switching to a branch that does not yet contain active products requires force to be true.
      SetDefaultBranchRequest request =
          SetDefaultBranchRequest.newBuilder()
              .setCatalog(catalog.toString())
              .setBranchId(branchId)
              .setForce(true)
              .build();

      client.setDefaultBranch(request);
      System.out.printf(
          "Successfully set default branch to %s for catalog %s.%n", branchId, catalogId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog and branch exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: SetDefaultBranch request failed for catalog "
              + catalogId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_catalogservice_set_default_branch]