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

// [START bigquerymigration_v2_migrationservice_migrationworkflow_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.migration.v2.GetMigrationWorkflowRequest;
import com.google.cloud.bigquery.migration.v2.MigrationServiceClient;
import com.google.cloud.bigquery.migration.v2.MigrationWorkflow;
import com.google.cloud.bigquery.migration.v2.MigrationWorkflowName;
import java.io.IOException;

public class GetMigrationWorkflow {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workflowId = "example-workflow_id";
    getMigrationWorkflow(projectId, locationId, workflowId);
  }

  public static void getMigrationWorkflow(String projectId, String locationId, String workflowId)
      throws Exception {
    try (MigrationServiceClient client = MigrationServiceClient.create()) {
      String name = MigrationWorkflowName.of(projectId, locationId, workflowId).toString();
      GetMigrationWorkflowRequest request =
          GetMigrationWorkflowRequest.newBuilder().setName(name).build();

      MigrationWorkflow workflow = client.getMigrationWorkflow(request);
      System.out.println("Workflow retrieved successfully: " + workflow.getName());
      System.out.println("Workflow display name: " + workflow.getDisplayName());
      System.out.println("Workflow state: " + workflow.getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetMigrationWorkflow request failed for workflow "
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
// [END bigquerymigration_v2_migrationservice_migrationworkflow_get]