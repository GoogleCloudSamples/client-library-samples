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

// [START bigquerymigration_v2alpha_migrationservice_migrationworkflows_list]
import com.google.cloud.bigquery.migration.v2alpha.MigrationServiceClient;
import com.google.cloud.bigquery.migration.v2alpha.MigrationWorkflow;
import java.io.IOException;

public class ListMigrationWorkflows {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listMigrationWorkflows(projectId, locationId);
  }

  public static void listMigrationWorkflows(String projectId, String locationId)
      throws IOException {
    try (MigrationServiceClient client = MigrationServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (MigrationWorkflow workflow : client.listMigrationWorkflows(parent).iterateAll()) {
        System.out.printf("Workflow Name: %s%n", workflow.getName());
        System.out.printf("Display Name: %s%n", workflow.getDisplayName());
        System.out.printf("State: %s%n", workflow.getState());
      }
    }
  }
}
// [END bigquerymigration_v2alpha_migrationservice_migrationworkflows_list]