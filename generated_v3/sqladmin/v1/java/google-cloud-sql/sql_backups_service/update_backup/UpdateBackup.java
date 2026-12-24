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

// [START sqladmin_v1_sqlbackupsservice_backup_update]
import com.google.cloud.sql.v1.Backup;
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlBackupsServiceClient;
import com.google.cloud.sql.v1.SqlBackupsServiceSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateBackup {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String backupId = "example-backup-id";
    updateBackup(projectId, backupId);
  }

  // Updates the description of an existing Cloud SQL final backup.
  public static void updateBackup(String projectId, String backupId) throws IOException {
    SqlBackupsServiceSettings settings = SqlBackupsServiceSettings.newHttpJsonBuilder().build();
    try (SqlBackupsServiceClient client = SqlBackupsServiceClient.create(settings)) {
      // Bind the resource path and updated fields for the final backup.
      Backup backup =
          Backup.newBuilder()
              .setName(String.format("projects/%s/backups/%s", projectId, backupId))
              .setDescription("Updated backup description")
              .build();

      // Specify the field mask to update only the description.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Operation response = client.updateBackup(backup, updateMask);
      System.out.println("Backup updated, operation name: " + response.getName());
    }
  }
}
// [END sqladmin_v1_sqlbackupsservice_backup_update]