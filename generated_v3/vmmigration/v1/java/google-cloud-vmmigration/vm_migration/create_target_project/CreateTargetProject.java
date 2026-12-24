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

// [START vmmigration_v1_vmmigration_targetproject_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.cloud.vmmigration.v1.TargetProject;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateTargetProject {

  public static void main(String[] args) throws Exception {
    String targetProjectId = "example-target-project-id";
    String projectId = "example-project-id";
    String locationId = "global";
    if (args.length >= 3) {
      targetProjectId = args[0];
      projectId = args[1];
      locationId = args[2];
    }
    createTargetProject(targetProjectId, projectId, locationId);
  }

  public static void createTargetProject(
      String targetProjectId, String projectId, String locationId) throws Exception {
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      TargetProject targetProject =
          TargetProject.newBuilder()
              .setProject(projectId)
              .setDescription("Target project for VM migration")
              .build();

      TargetProject response =
          client.createTargetProjectAsync(parent, targetProject, targetProjectId).get();
      System.out.println("Created target project: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the ID is unique and does not already exist: " + e.getMessage());
    } catch (FailedPreconditionException e) {
      System.err.println(
          "Error: Verify that the target project is not already configured: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateTargetProject request failed for target project %s in project %s and location %s: %s",
              targetProjectId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof AlreadyExistsException) {
        System.err.println(
            "Error: Verify that the ID is unique and does not already exist: "
                + cause.getMessage());
      } else if (cause instanceof FailedPreconditionException) {
        System.err.println(
            "Error: Verify that the target project is not already configured: "
                + cause.getMessage());
      } else {
        System.err.println(
            String.format(
                "Error: CreateTargetProject operation failed for target project %s in project %s and location %s: %s",
                targetProjectId, projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: CreateTargetProject operation was interrupted for target project %s in project %s and location %s: %s",
              targetProjectId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println("Error: Failed to create VmMigrationClient: " + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_targetproject_create]