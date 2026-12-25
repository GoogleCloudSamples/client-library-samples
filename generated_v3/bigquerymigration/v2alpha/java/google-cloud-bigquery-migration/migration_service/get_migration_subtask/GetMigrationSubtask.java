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

package com.google.cloud.bigquery.migration.v2alpha;

// [START bigquerymigration_v2alpha_migrationservice_migrationsubtask_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.migration.v2alpha.MigrationServiceClient;
import com.google.cloud.bigquery.migration.v2alpha.MigrationSubtask;
import com.google.cloud.bigquery.migration.v2alpha.MigrationSubtaskName;
import java.io.IOException;

public class GetMigrationSubtask {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workflowId = "example-workflow_id";
    String subtaskId = "example-subtask_id";
    getMigrationSubtask(projectId, locationId, workflowId, subtaskId);
  }

  public static void getMigrationSubtask(
      String projectId, String locationId, String workflowId, String subtaskId) throws Exception {
    try (MigrationServiceClient client = MigrationServiceClient.create()) {
      String name =
          MigrationSubtaskName.of(projectId, locationId, workflowId, subtaskId).toString();

      MigrationSubtask subtask = client.getMigrationSubtask(name);

      System.out.println("Retrieved subtask: " + subtask.getName());
      System.out.println("Subtask state: " + subtask.getState());
      System.out.println("Subtask type: " + subtask.getType());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetMigrationSubtask request failed for subtask "
              + subtaskId
              + " in workflow "
              + workflowId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END bigquerymigration_v2alpha_migrationservice_migrationsubtask_get]