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

// [START vmmigration_v1_vmmigration_targetproject_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.vmmigration.v1.TargetProject;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import java.io.IOException;

public class GetTargetProject {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String targetProjectId = "example-target-project-id";
    getTargetProject(projectId, locationId, targetProjectId);
  }

  public static void getTargetProject(String projectId, String locationId, String targetProjectId)
      throws Exception {
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/targetProjects/%s", projectId, locationId, targetProjectId);
      TargetProject targetProject = client.getTargetProject(name);
      System.out.println("Retrieved target project: " + targetProject.getName());
      System.out.println("Target project destination: " + targetProject.getProject());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetTargetProject request failed for target project %s in project %s and"
                  + " location %s: %s",
              targetProjectId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize VmMigrationClient: " + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_targetproject_get]