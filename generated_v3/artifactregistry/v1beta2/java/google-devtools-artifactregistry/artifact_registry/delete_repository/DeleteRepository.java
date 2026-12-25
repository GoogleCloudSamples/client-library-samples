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

package com.google.devtools.artifactregistry.v1beta2;

// [START artifactregistry_v1beta2_artifactregistry_repository_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.artifactregistry.v1beta2.ArtifactRegistryClient;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteRepository {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    deleteRepository(projectId, locationId, repositoryId);
  }

  public static void deleteRepository(String projectId, String locationId, String repositoryId)
      throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s", projectId, locationId, repositoryId);

      // DeleteRepository is a long-running operation; wait for it to complete.
      client.deleteRepositoryAsync(name).get(3, TimeUnit.MINUTES);
      System.out.println("Repository deleted: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the repository exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteRepository request failed for repository "
              + repositoryId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteRepository operation was interrupted for repository "
              + repositoryId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteRepository operation timed out for repository "
              + repositoryId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the repository exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: DeleteRepository request failed for repository "
                + repositoryId
                + " in location "
                + locationId
                + " of project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteRepository operation failed for repository "
                + repositoryId
                + " in location "
                + locationId
                + " of project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize ArtifactRegistryClient: " + e.getMessage());
    }
  }
}
// [END artifactregistry_v1beta2_artifactregistry_repository_delete]