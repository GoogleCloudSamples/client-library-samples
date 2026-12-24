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

// [START dataform_v1beta1_dataform_move_file]
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.MoveFileRequest;
import com.google.cloud.dataform.v1beta1.WorkspaceName;
import java.io.IOException;

public class MoveFile {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    String newPath = "definitions/renamed_view.sql";
    String path = "definitions/first_view.sql";
    moveFile(projectId, locationId, repositoryId, workspaceId, newPath, path);
  }

  public static void moveFile(
      String projectId,
      String locationId,
      String repositoryId,
      String workspaceId,
      String newPath,
      String path)
      throws IOException {
    // Initialize client that will be automatically closed at the end of the block.
    try (DataformClient client = DataformClient.create()) {
      String workspace =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();

      MoveFileRequest request =
          MoveFileRequest.newBuilder()
              .setWorkspace(workspace)
              .setPath(path)
              .setNewPath(newPath)
              .build();

      client.moveFile(request);
      System.out.printf("File moved successfully from %s to %s%n", path, newPath);
    }
  }
}
// [END dataform_v1beta1_dataform_move_file]