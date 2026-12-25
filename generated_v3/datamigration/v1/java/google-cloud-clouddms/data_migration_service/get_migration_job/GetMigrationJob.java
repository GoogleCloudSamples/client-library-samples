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

// [START datamigration_v1_datamigrationservice_migrationjob_get]
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.GetMigrationJobRequest;
import com.google.cloud.clouddms.v1.MigrationJob;
import com.google.cloud.clouddms.v1.MigrationJobName;
import java.io.IOException;

public class GetMigrationJob {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String migrationJobId = "example-migration-job-id";
    getMigrationJob(projectId, locationId, migrationJobId);
  }

  public static void getMigrationJob(String projectId, String locationId, String migrationJobId)
      throws IOException {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      String name = MigrationJobName.of(projectId, locationId, migrationJobId).toString();

      GetMigrationJobRequest request =
          GetMigrationJobRequest.newBuilder().setName(name).build();

      MigrationJob migrationJob = client.getMigrationJob(request);

      System.out.println("Migration job name: " + migrationJob.getName());
      System.out.println("Display name: " + migrationJob.getDisplayName());
      System.out.println("State: " + migrationJob.getState());
      System.out.println("Type: " + migrationJob.getType());
    }
  }
}
// [END datamigration_v1_datamigrationservice_migrationjob_get]