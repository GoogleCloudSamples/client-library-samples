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

package com.google.cloud.datamigration.v1;

// [START datamigration_v1_datamigrationservice_migrationjob_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.MigrationJobName;
import com.google.cloud.clouddms.v1.OperationMetadata;
import com.google.protobuf.Empty;
import java.util.concurrent.TimeUnit;

public class DeleteMigrationJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String migrationJobId = "example-migration-job-id";
    deleteMigrationJob(projectId, locationId, migrationJobId);
  }

  public static void deleteMigrationJob(
      String projectId, String locationId, String migrationJobId) throws Exception {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      String name = MigrationJobName.of(projectId, locationId, migrationJobId).toString();

      // Wait for the long-running operation to complete.
      OperationFuture<Empty, OperationMetadata> operation = client.deleteMigrationJobAsync(name);
      operation.get(10, TimeUnit.MINUTES);

      System.out.println("Deleted migration job: " + name);
    }
  }
}
// [END datamigration_v1_datamigrationservice_migrationjob_delete]