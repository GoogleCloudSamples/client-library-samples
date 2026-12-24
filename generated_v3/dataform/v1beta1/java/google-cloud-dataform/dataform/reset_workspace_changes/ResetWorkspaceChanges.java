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

// [START dataform_v1beta1_dataform_reset_workspace_changes]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.ResetWorkspaceChangesRequest;
import com.google.cloud.dataform.v1beta1.WorkspaceName;

public class ResetWorkspaceChanges {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String workspaceId = "example-workspace_id";
    resetWorkspaceChanges(projectId, locationId, repositoryId, workspaceId);
  }

  public static void resetWorkspaceChanges(
      String projectId, String locationId, String repositoryId, String workspaceId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();
      ResetWorkspaceChangesRequest request =
          ResetWorkspaceChangesRequest.newBuilder().setName(name).build();

      client.resetWorkspaceChanges(request);
      System.out.println("Reset workspace changes successfully: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: ResetWorkspaceChanges request failed for workspace "
              + workspaceId
              + " in repository "
              + repositoryId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_reset_workspace_changes]