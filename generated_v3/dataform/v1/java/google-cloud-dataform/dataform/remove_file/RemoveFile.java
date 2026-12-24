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

// [START dataform_v1_dataform_remove_file]
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.DataformSettings;
import com.google.cloud.dataform.v1.RemoveFileRequest;
import com.google.cloud.dataform.v1.WorkspaceName;

public class RemoveFile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String workspaceId = "example-workspace_id";
    String path = "example-path";
    removeFile(projectId, locationId, repositoryId, workspaceId, path);
  }

  public static void removeFile(
      String projectId, String locationId, String repositoryId, String workspaceId, String path)
      throws Exception {
    try (DataformClient client =
        DataformClient.create(DataformSettings.newHttpJsonBuilder().build())) {
      String workspace =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();
      RemoveFileRequest request =
          RemoveFileRequest.newBuilder()
              .setWorkspace(workspace)
              .setPath(path)
              .build();
      client.removeFile(request);
      System.out.println("Removed file: " + path);
    }
  }
}
// [END dataform_v1_dataform_remove_file]