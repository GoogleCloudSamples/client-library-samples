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

// [START dataform_v1beta1_dataform_read_repository_file]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.ReadRepositoryFileRequest;
import com.google.cloud.dataform.v1beta1.ReadRepositoryFileResponse;
import com.google.cloud.dataform.v1beta1.RepositoryName;

public class ReadRepositoryFile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    readRepositoryFile(projectId, locationId, repositoryId);
  }

  public static void readRepositoryFile(String projectId, String locationId, String repositoryId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataformClient client = DataformClient.create()) {
      String path = "workflow_settings.yaml";
      String name = RepositoryName.of(projectId, locationId, repositoryId).toString();

      ReadRepositoryFileRequest request =
          ReadRepositoryFileRequest.newBuilder().setName(name).setPath(path).build();

      ReadRepositoryFileResponse response = client.readRepositoryFile(request);
      System.out.println("File contents:\n" + response.getContents().toStringUtf8());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ReadRepositoryFile request failed for repository %s in location %s, project %s: %s",
              repositoryId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END dataform_v1beta1_dataform_read_repository_file]