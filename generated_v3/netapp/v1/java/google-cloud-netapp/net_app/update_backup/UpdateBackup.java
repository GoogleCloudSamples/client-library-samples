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

package com.google.cloud.netapp.v1;

// [START netapp_v1_netapp_backup_update]
import com.google.cloud.netapp.v1.Backup;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.protobuf.FieldMask;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupVaultId = "example-backup_vault_id";
    String backupId = "example-backup_id";
    updateBackup(projectId, locationId, backupVaultId, backupId);
  }

  public static void updateBackup(
      String projectId, String locationId, String backupVaultId, String backupId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String backupName =
          String.format(
              "projects/%s/locations/%s/backupVaults/%s/backups/%s",
              projectId, locationId, backupVaultId, backupId);

      Backup backup =
          Backup.newBuilder()
              .setName(backupName)
              .setDescription("Updated backup description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Backup response = client.updateBackupAsync(backup, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Backup updated successfully: " + response.getName());
    }
  }
}
// [END netapp_v1_netapp_backup_update]