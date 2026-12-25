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

// [START dataform_v1beta1_dataform_remove_file]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.RemoveFileRequest;
import com.google.cloud.dataform.v1beta1.WorkspaceName;
import java.io.IOException;

public class RemoveFile {

  public static void main(String[] args) throws Exception {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    removeFile(projectId, locationId, repositoryId, workspaceId);
  }

  public static void removeFile(
      String projectId, String locationId, String repositoryId, String workspaceId)
      throws Exception {
    String path = "definitions/example.sqlx";
    String workspace =
        WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();

    try (DataformClient client = DataformClient.create()) {
      RemoveFileRequest request =
          RemoveFileRequest.newBuilder()
              .setWorkspace(workspace)
              .setPath(path)
              .build();

      client.removeFile(request);
      System.out.println("Removed file: " + path);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the workspace and file exist and the file path is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: RemoveFile operation failed for workspace "
              + workspaceId
              + " and file "
              + path
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize DataformClient: " + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_remove_file]