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

package com.google.cloud.bigquerymigration.v2;

// [START bigquerymigration_v2_migrationservice_migrationworkflow_delete]
import com.google.cloud.bigquery.migration.v2.MigrationServiceClient;
import com.google.cloud.bigquery.migration.v2.MigrationWorkflowName;
import java.io.IOException;

public class DeleteMigrationWorkflow {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us";
    String workflowId = "example-workflow-id";
    deleteMigrationWorkflow(projectId, locationId, workflowId);
  }

  /** Deletes a BigQuery Migration workflow by project, location, and workflow ID. */
  public static void deleteMigrationWorkflow(String projectId, String locationId, String workflowId)
      throws IOException {
    try (MigrationServiceClient client = MigrationServiceClient.create()) {
      String name = MigrationWorkflowName.of(projectId, locationId, workflowId).toString();
      client.deleteMigrationWorkflow(name);
      System.out.printf("Deleted migration workflow: %s%n", name);
    }
  }
}
// [END bigquerymigration_v2_migrationservice_migrationworkflow_delete]