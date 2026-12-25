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

// [START artifactregistry_v1_artifactregistry_repository_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteRepository {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    deleteRepository(projectId, locationId, repositoryId);
  }

  public static void deleteRepository(String projectId, String locationId, String repositoryId)
      throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s", projectId, locationId, repositoryId);

      // DeleteRepository is a long-running operation; wait for it to complete.
      client.deleteRepositoryAsync(name).get();
      System.out.println("Deleted repository: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteRepository request failed for repository "
              + repositoryId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteRepository operation was interrupted for repository "
              + repositoryId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteRepository operation failed for repository "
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
// [END artifactregistry_v1_artifactregistry_repository_delete]