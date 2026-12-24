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

// [START retail_v2alpha_branchservice_branch_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.Branch;
import com.google.cloud.retail.v2alpha.BranchName;
import com.google.cloud.retail.v2alpha.BranchServiceClient;
import com.google.cloud.retail.v2alpha.GetBranchRequest;

public class GetBranch {

  public static void main(String[] args) throws Exception {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    String branchId = "0";
    getBranch(projectId, locationId, catalogId, branchId);
  }

  public static void getBranch(
      String projectId, String locationId, String catalogId, String branchId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (BranchServiceClient client = BranchServiceClient.create()) {
      String name = BranchName.of(projectId, locationId, catalogId, branchId).toString();

      GetBranchRequest request = GetBranchRequest.newBuilder().setName(name).build();

      Branch branch = client.getBranch(request);

      System.out.println("Branch name: " + branch.getName());
      System.out.println("Display name: " + branch.getDisplayName());
      System.out.println("Is default: " + branch.getIsDefault());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the branch exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetBranch request failed for branch %s in catalog %s, location %s, project %s: %s",
              branchId, catalogId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_branchservice_branch_get]