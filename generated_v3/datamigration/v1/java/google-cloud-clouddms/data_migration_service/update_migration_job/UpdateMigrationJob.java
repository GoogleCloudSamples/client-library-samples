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

// [START datamigration_v1_datamigrationservice_migrationjob_update]
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.MigrationJob;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateMigrationJob {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String migrationJobId = "example-migration-job-id";
    updateMigrationJob(projectId, locationId, migrationJobId);
  }

  public static void updateMigrationJob(String projectId, String locationId, String migrationJobId)
      throws IOException, ExecutionException, InterruptedException {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      MigrationJob migrationJob =
          MigrationJob.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/migrationJobs/%s",
                      projectId, locationId, migrationJobId))
              .setDisplayName("Updated Migration Job")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // Wait for the long-running operation to complete
      MigrationJob response = client.updateMigrationJobAsync(migrationJob, updateMask).get();

      System.out.println("Updated migration job: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END datamigration_v1_datamigrationservice_migrationjob_update]