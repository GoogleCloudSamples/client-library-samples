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

// [START artifactregistry_v1_artifactregistry_package_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.DeletePackageRequest;
import com.google.devtools.artifactregistry.v1.PackageName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeletePackage {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String packageId = "example-package_id";
    deletePackage(projectId, locationId, repositoryId, packageId);
  }

  public static void deletePackage(
      String projectId, String locationId, String repositoryId, String packageId)
      throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name = PackageName.of(projectId, locationId, repositoryId, packageId).toString();
      DeletePackageRequest request = DeletePackageRequest.newBuilder().setName(name).build();

      // DeletePackage is a long-running operation; wait for it to complete.
      client.deletePackageAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Package deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeletePackage request failed for package "
              + packageId
              + " in repository "
              + repositoryId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            "Error: DeletePackage request failed for package "
                + packageId
                + " in repository "
                + repositoryId
                + ", location "
                + locationId
                + ", project "
                + projectId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: DeletePackage operation failed for package "
                + packageId
                + " in repository "
                + repositoryId
                + ", location "
                + locationId
                + ", project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeletePackage operation interrupted for package "
              + packageId
              + " in repository "
              + repositoryId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeletePackage operation timed out for package "
              + packageId
              + " in repository "
              + repositoryId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ArtifactRegistryClient for package "
              + packageId
              + " in repository "
              + repositoryId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END artifactregistry_v1_artifactregistry_package_delete]