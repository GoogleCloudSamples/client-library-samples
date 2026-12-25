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

package com.google.devtools.artifactregistry.v1;

// [START artifactregistry_v1_artifactregistry_file_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import java.io.IOException;

public class GetFile {

  public static void main(String[] args) throws Exception {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String fileId = "example-file-id";
    getFile(projectId, locationId, repositoryId, fileId);
  }

  // Retrieve metadata for a file in an Artifact Registry repository.
  public static void getFile(
      String projectId, String locationId, String repositoryId, String fileId) throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/files/%s",
              projectId, locationId, repositoryId, fileId);

      GetFileRequest request = GetFileRequest.newBuilder().setName(name).build();
      File response = client.getFile(request);

      System.out.println("File: " + response.getName());
      System.out.println("Size: " + response.getSizeBytes() + " bytes");
      System.out.println("Create time: " + response.getCreateTime());
      System.out.println("Update time: " + response.getUpdateTime());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetFile request failed for file %s in repository %s, location %s, project %s: %s",
              fileId, repositoryId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END artifactregistry_v1_artifactregistry_file_get]