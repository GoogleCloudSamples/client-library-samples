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

package com.google.cloud.dataform.v1;

// [START dataform_v1_dataform_move_directory]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.MoveDirectoryRequest;
import com.google.cloud.dataform.v1.WorkspaceName;

public class MoveDirectory {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    moveDirectory(projectId, locationId, repositoryId, workspaceId);
  }

  public static void moveDirectory(
      String projectId, String locationId, String repositoryId, String workspaceId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String newPath = "example-directory-moved";
      String path = "example-directory";
      String workspace =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();

      MoveDirectoryRequest request =
          MoveDirectoryRequest.newBuilder()
              .setWorkspace(workspace)
              .setPath(path)
              .setNewPath(newPath)
              .build();

      client.moveDirectory(request);
      System.out.println("Moved directory from " + path + " to " + newPath);
    } catch (ApiException e) {
      System.err.println(
          "Error: MoveDirectory request failed for workspace "
              + workspaceId
              + " in repository "
              + repositoryId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1_dataform_move_directory]