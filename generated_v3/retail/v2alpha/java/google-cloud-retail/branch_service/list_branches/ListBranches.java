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

// [START retail_v2alpha_branchservice_branches_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.Branch;
import com.google.cloud.retail.v2alpha.BranchServiceClient;
import com.google.cloud.retail.v2alpha.CatalogName;
import com.google.cloud.retail.v2alpha.ListBranchesResponse;
import java.io.IOException;

public class ListBranches {

  public static void main(String[] args) throws Exception {
    // Provide the Google Cloud project ID hosting the Retail catalog.
    String projectId = "example-project-id";
    // Specify the Retail catalog location, typically 'global'.
    String locationId = "global";
    // Specify the Retail catalog ID under which to list branches, typically 'default_catalog'.
    String catalogId = "default_catalog";

    listBranches(projectId, locationId, catalogId);
  }

  public static void listBranches(String projectId, String locationId, String catalogId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (BranchServiceClient client = BranchServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();

      ListBranchesResponse response = client.listBranches(parent);

      for (Branch branch : response.getBranchesList()) {
        System.out.println("Branch name: " + branch.getName());
        System.out.println("Display name: " + branch.getDisplayName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListBranches request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create BranchServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2alpha_branchservice_branches_list]