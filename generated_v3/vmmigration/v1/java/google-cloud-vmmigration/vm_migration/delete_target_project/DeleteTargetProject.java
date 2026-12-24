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

package com.google.cloud.vmmigration.v1;

// [START vmmigration_v1_vmmigration_targetproject_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.vmmigration.v1.TargetProjectName;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteTargetProject {

  public static void main(String[] args) throws Exception {
    // TargetProject resources are global.
    String projectId = "example-project-id";
    String locationId = "global";
    String targetProjectId = "example-target-project-id";
    deleteTargetProject(projectId, locationId, targetProjectId);
  }

  public static void deleteTargetProject(
      String projectId, String locationId, String targetProjectId) throws Exception {
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String name = TargetProjectName.of(projectId, locationId, targetProjectId).toString();

      try {
        // Deleting a target project is a long-running operation; block until completion.
        client.deleteTargetProjectAsync(name).get(10, TimeUnit.MINUTES);
        System.out.println("Deleted target project: " + name);
      } catch (NotFoundException e) {
        System.err.println(
            "Error: Check that the target project exists and the ID is correct: "
                + e.getMessage());
      } catch (ApiException e) {
        System.err.println(
            "Error: DeleteTargetProject request failed for target project "
                + targetProjectId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
      } catch (ExecutionException e) {
        if (e.getCause() instanceof NotFoundException) {
          System.err.println(
              "Error: Check that the target project exists and the ID is correct: "
                  + e.getCause().getMessage());
        } else if (e.getCause() instanceof ApiException) {
          System.err.println(
              "Error: DeleteTargetProject request failed for target project "
                  + targetProjectId
                  + " in location "
                  + locationId
                  + " and project "
                  + projectId
                  + ": "
                  + e.getCause().getMessage());
        } else {
          System.err.println(
              "Error: DeleteTargetProject operation failed for target project "
                  + targetProjectId
                  + " in location "
                  + locationId
                  + " and project "
                  + projectId
                  + ": "
                  + e.getMessage());
        }
      } catch (InterruptedException e) {
        System.err.println(
            "Error: DeleteTargetProject operation was interrupted for target project "
                + targetProjectId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
        Thread.currentThread().interrupt();
      } catch (TimeoutException e) {
        System.err.println(
            "Error: DeleteTargetProject operation timed out for target project "
                + targetProjectId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END vmmigration_v1_vmmigration_targetproject_delete]