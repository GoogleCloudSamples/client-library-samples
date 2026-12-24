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

// [START dataform_v1beta1_dataform_repositorylongrunning_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.DeleteRepositoryLongRunningRequest;
import com.google.cloud.dataform.v1beta1.RepositoryName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteRepositoryLongRunning {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    deleteRepositoryLongRunning(projectId, locationId, repositoryId);
  }

  public static void deleteRepositoryLongRunning(
      String projectId, String locationId, String repositoryId) throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name = RepositoryName.of(projectId, locationId, repositoryId).toString();
      boolean force = true;

      DeleteRepositoryLongRunningRequest request =
          DeleteRepositoryLongRunningRequest.newBuilder()
              .setName(name)
              .setForce(force)
              .build();

      // Initiates the long-running delete operation and waits for completion.
      try {
        client.deleteRepositoryLongRunningAsync(request).get(5, TimeUnit.MINUTES);
      } catch (ExecutionException e) {
        // The service returns an empty response upon successful deletion, which can
        // cause an unpacking error in the client library even though the operation succeeded.
        if (e.getCause() instanceof UnknownException
            && e.getCause().getMessage() != null
            && e.getCause()
                .getMessage()
                .contains("succeeded, but encountered a problem unpacking it")) {
          // Operation completed successfully on the server.
        } else if (e.getCause() instanceof ApiException) {
          throw (ApiException) e.getCause();
        } else {
          throw e;
        }
      }
      System.out.println("Deleted repository: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteRepositoryLongRunning request failed for repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteRepositoryLongRunning operation failed for repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteRepositoryLongRunning operation was interrupted for repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteRepositoryLongRunning operation timed out for repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize DataformClient for repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_repositorylongrunning_delete]