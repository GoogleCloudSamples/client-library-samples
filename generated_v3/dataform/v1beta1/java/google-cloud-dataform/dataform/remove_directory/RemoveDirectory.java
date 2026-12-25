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

// [START dataform_v1beta1_dataform_remove_directory]
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.RemoveDirectoryRequest;
import com.google.cloud.dataform.v1beta1.WorkspaceName;
import java.io.IOException;

public class RemoveDirectory {

  public static void main(String[] args) throws IOException {
    // Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    String path = "example-path";
    removeDirectory(projectId, locationId, repositoryId, workspaceId, path);
  }

  /** Removes a directory and its contents from a Dataform workspace. */
  public static void removeDirectory(
      String projectId, String locationId, String repositoryId, String workspaceId, String path)
      throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataformClient client = DataformClient.create()) {
      String workspace =
          WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();

      RemoveDirectoryRequest request =
          RemoveDirectoryRequest.newBuilder()
              .setWorkspace(workspace)
              .setPath(path)
              .build();

      client.removeDirectory(request);
      System.out.println("Removed directory: " + path);
    }
  }
}
// [END dataform_v1beta1_dataform_remove_directory]