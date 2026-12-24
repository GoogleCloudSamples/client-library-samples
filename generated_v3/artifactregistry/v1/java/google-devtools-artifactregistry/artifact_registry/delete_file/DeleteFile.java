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

// [START artifactregistry_v1_artifactregistry_file_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteFile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String fileId = "example-file_id";
    deleteFile(projectId, locationId, repositoryId, fileId);
  }

  public static void deleteFile(
      String projectId, String locationId, String repositoryId, String fileId) throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/files/%s",
              projectId, locationId, repositoryId, fileId);

      // DeleteFile is a long-running operation; wait for it to complete.
      client.deleteFileAsync(name).get(3, TimeUnit.MINUTES);
      System.out.println("File deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the file exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteFile request failed for file "
              + fileId
              + " in repository "
              + repositoryId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          "Error: DeleteFile operation failed or timed out for file "
              + fileId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ArtifactRegistryClient: " + e.getMessage());
    }
  }
}
// [END artifactregistry_v1_artifactregistry_file_delete]