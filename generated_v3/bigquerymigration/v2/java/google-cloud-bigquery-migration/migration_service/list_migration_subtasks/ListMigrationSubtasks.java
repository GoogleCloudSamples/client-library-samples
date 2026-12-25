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

package com.google.cloud.bigquery.migration.v2;

// [START bigquerymigration_v2_migrationservice_migrationsubtasks_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.migration.v2.MigrationServiceClient;
import com.google.cloud.bigquery.migration.v2.MigrationSubtask;
import com.google.cloud.bigquery.migration.v2.MigrationWorkflowName;
import java.io.IOException;

public class ListMigrationSubtasks {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String workflowId = "example-workflow-id";
    listMigrationSubtasks(projectId, locationId, workflowId);
  }

  public static void listMigrationSubtasks(
      String projectId, String locationId, String workflowId) throws Exception {
    try (MigrationServiceClient client = MigrationServiceClient.create()) {
      String parent = MigrationWorkflowName.of(projectId, locationId, workflowId).toString();

      for (MigrationSubtask subtask : client.listMigrationSubtasks(parent).iterateAll()) {
        System.out.println("Subtask name: " + subtask.getName());
        System.out.println("Subtask state: " + subtask.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListMigrationSubtasks request failed for workflow "
              + workflowId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END bigquerymigration_v2_migrationservice_migrationsubtasks_list]