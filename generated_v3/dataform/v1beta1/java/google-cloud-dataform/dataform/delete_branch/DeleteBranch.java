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

package com.google.cloud.dataform.v1beta1;

// [START dataform_v1beta1_dataform_branch_delete]
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.DeleteBranchRequest;
import java.io.IOException;

public class DeleteBranch {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    String branch = "example-branch";
    deleteBranch(projectId, locationId, repositoryId, workspaceId, branch);
  }

  public static void deleteBranch(
      String projectId, String locationId, String repositoryId, String workspaceId, String branch)
      throws IOException {
    // Initialize the Dataform client using Application Default Credentials.
    try (DataformClient client = DataformClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/workspaces/%s",
              projectId, locationId, repositoryId, workspaceId);

      DeleteBranchRequest request =
          DeleteBranchRequest.newBuilder()
              .setName(name)
              .setBranch(branch)
              .setForce(true)
              .build();

      client.deleteBranch(request);
      System.out.printf("Deleted branch '%s' from workspace '%s'%n", branch, name);
    }
  }
}
// [END dataform_v1beta1_dataform_branch_delete]