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

// [START sqladmin_v1_sqlbackupsservice_backup_get]
import com.google.cloud.sql.v1.Backup;
import com.google.cloud.sql.v1.GetBackupRequest;
import com.google.cloud.sql.v1.SqlBackupsServiceClient;
import com.google.cloud.sql.v1.SqlBackupsServiceSettings;
import java.io.IOException;

public class GetBackup {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String backupId = "example-backup-id";
    getBackup(projectId, backupId);
  }

  // Retrieves details of an existing Cloud SQL backup.
  public static void getBackup(String projectId, String backupId) throws IOException {
    // Initialize client using Application Default Credentials (ADC) and HTTP/JSON transport.
    SqlBackupsServiceSettings settings = SqlBackupsServiceSettings.newHttpJsonBuilder().build();
    try (SqlBackupsServiceClient client = SqlBackupsServiceClient.create(settings)) {
      String name = String.format("projects/%s/backups/%s", projectId, backupId);
      GetBackupRequest request = GetBackupRequest.newBuilder()
          .setName(name)
          .build();

      Backup backup = client.getBackup(request);
      System.out.println("Backup Name: " + backup.getName());
      System.out.println("Instance: " + backup.getInstance());
      System.out.println("Location: " + backup.getLocation());
      System.out.println("State: " + backup.getState());
      System.out.println("Type: " + backup.getType());
    } catch (IOException | RuntimeException e) {
      System.err.println(
          "error: failed to get backup " + backupId + " in project " + projectId + ": " + e.getMessage());
      throw e;
    }
  }
}
// [END sqladmin_v1_sqlbackupsservice_backup_get]