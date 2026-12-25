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

// [START dataform_v1beta1_dataform_checkout_workspace_branch]
import com.google.cloud.dataform.v1beta1.CheckoutWorkspaceBranchRequest;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.WorkspaceName;
import java.io.IOException;

public class CheckoutWorkspaceBranch {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    String branch = "example-branch";
    checkoutWorkspaceBranch(projectId, locationId, repositoryId, workspaceId, branch);
  }

  public static void checkoutWorkspaceBranch(
      String projectId,
      String locationId,
      String repositoryId,
      String workspaceId,
      String branch)
      throws IOException {
    // Initialize client to interact with the Dataform service.
    try (DataformClient client = DataformClient.create()) {
      String name =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();
      CheckoutWorkspaceBranchRequest request =
          CheckoutWorkspaceBranchRequest.newBuilder()
              .setName(name)
              .setBranch(branch)
              .build();

      client.checkoutWorkspaceBranch(request);
      System.out.printf("Checked out branch '%s' in workspace '%s'.%n", branch, name);
    }
  }
}
// [END dataform_v1beta1_dataform_checkout_workspace_branch]