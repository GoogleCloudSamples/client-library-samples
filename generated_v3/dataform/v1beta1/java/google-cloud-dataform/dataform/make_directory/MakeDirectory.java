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

// [START dataform_v1beta1_dataform_make_directory]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.MakeDirectoryRequest;
import com.google.cloud.dataform.v1beta1.WorkspaceName;

public class MakeDirectory {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String workspaceId = "example-workspace-id";
    makeDirectory(projectId, locationId, repositoryId, workspaceId);
  }

  public static void makeDirectory(
      String projectId, String locationId, String repositoryId, String workspaceId)
      throws Exception {
    String path = "definitions/demo_dir";
    String workspace =
        WorkspaceName.of(projectId, locationId, repositoryId, workspaceId).toString();

    try (DataformClient client = DataformClient.create()) {
      MakeDirectoryRequest request =
          MakeDirectoryRequest.newBuilder()
              .setWorkspace(workspace)
              .setPath(path)
              .build();

      client.makeDirectory(request);
      System.out.println("Created directory: " + path);
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Check if the directory already exists: " + e.getMessage());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the workspace exists and the resource identifiers are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: MakeDirectory request failed for directory "
              + path
              + " in workspace "
              + workspaceId
              + " for repository "
              + repositoryId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_make_directory]