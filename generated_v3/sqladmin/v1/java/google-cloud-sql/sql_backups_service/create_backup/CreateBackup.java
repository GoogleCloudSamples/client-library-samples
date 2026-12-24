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

package com.google.cloud.sql.v1;

// [START sqladmin_v1_sqlbackupsservice_backup_create]
import com.google.cloud.sql.v1.Backup;
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlBackupsServiceClient;
import com.google.cloud.sql.v1.SqlBackupsServiceSettings;
import java.io.IOException;

public class CreateBackup {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    createBackup(projectId, instanceId);
  }

  /** Creates an on-demand backup for a Cloud SQL instance. */
  public static void createBackup(String projectId, String instanceId) throws IOException {
    SqlBackupsServiceSettings settings = SqlBackupsServiceSettings.newHttpJsonBuilder().build();
    try (SqlBackupsServiceClient client = SqlBackupsServiceClient.create(settings)) {
      String parent = String.format("projects/%s", projectId);
      Backup backup =
          Backup.newBuilder()
              .setInstance(instanceId)
              .setDescription("Manual on-demand backup")
              .build();

      Operation response = client.createBackup(parent, backup);
      System.out.printf("Operation Name: %s%n", response.getName());
      System.out.printf("Status: %s%n", response.getStatus());
      System.out.printf("Target ID: %s%n", response.getTargetId());
    }
  }
}
// [END sqladmin_v1_sqlbackupsservice_backup_create]