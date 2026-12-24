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

package com.google.cloud.bigquerymigration.v2alpha;

// [START bigquerymigration_v2alpha_migrationservice_migrationworkflow_get]
import com.google.cloud.bigquery.migration.v2alpha.MigrationServiceClient;
import com.google.cloud.bigquery.migration.v2alpha.MigrationWorkflow;
import com.google.cloud.bigquery.migration.v2alpha.MigrationWorkflowName;
import java.io.IOException;

public class GetMigrationWorkflow {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String workflowId = "example-workflow-id";
    getMigrationWorkflow(projectId, locationId, workflowId);
  }

  public static void getMigrationWorkflow(String projectId, String locationId, String workflowId)
      throws IOException {
    try (MigrationServiceClient client = MigrationServiceClient.create()) {
      String name = MigrationWorkflowName.of(projectId, locationId, workflowId).toString();
      MigrationWorkflow response = client.getMigrationWorkflow(name);

      System.out.println("Successfully retrieved migration workflow: " + response.getName());
      System.out.println("Workflow display name: " + response.getDisplayName());
      System.out.println("Workflow state: " + response.getState());
    }
  }
}
// [END bigquerymigration_v2alpha_migrationservice_migrationworkflow_get]