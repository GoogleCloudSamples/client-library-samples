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

package com.google.cloud.notebooks.v1;

// [START notebooks_v1_notebookservice_execution_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.notebooks.v1.NotebookServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteExecution {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String executionId = "example-execution-id";
    deleteExecution(projectId, locationId, executionId);
  }

  public static void deleteExecution(String projectId, String locationId, String executionId) {
    try (NotebookServiceClient client = NotebookServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/executions/%s", projectId, locationId, executionId);

      // DeleteExecution is a long-running operation; wait for it to complete.
      client.deleteExecutionAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted execution: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteExecution operation failed for execution %s in project %s and location %s: %s",
              executionId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            String.format(
                "Error: DeleteExecution operation failed for execution %s in project %s and location %s: %s",
                executionId, projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: DeleteExecution operation was interrupted for execution %s in project %s and location %s: %s",
              executionId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          String.format(
              "Error: DeleteExecution operation timed out for execution %s in project %s and location %s: %s",
              executionId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create NotebookServiceClient: " + e.getMessage());
    }
  }
}
// [END notebooks_v1_notebookservice_execution_delete]