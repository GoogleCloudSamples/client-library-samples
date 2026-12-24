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

// [START netapp_v1_netapp_restore_backup_files]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.RestoreBackupFilesRequest;
import com.google.cloud.netapp.v1.RestoreBackupFilesResponse;

public class RestoreBackupFiles {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupVaultId = "example-backup_vault_id";
    String backupId = "example-backup_id";
    String volumeId = "example-volume_id";
    restoreBackupFiles(projectId, locationId, backupVaultId, backupId, volumeId);
  }

  public static void restoreBackupFiles(
      String projectId, String locationId, String backupVaultId, String backupId, String volumeId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/volumes/%s", projectId, locationId, volumeId);
      String fileList = "/file1.txt";
      String backup =
          String.format(
              "projects/%s/locations/%s/backupVaults/%s/backups/%s",
              projectId, locationId, backupVaultId, backupId);
      String restoreDestinationPath = "/restored/";

      RestoreBackupFilesRequest request =
          RestoreBackupFilesRequest.newBuilder()
              .setName(name)
              .setBackup(backup)
              .addFileList(fileList)
              .setRestoreDestinationPath(restoreDestinationPath)
              .build();

      RestoreBackupFilesResponse response = client.restoreBackupFilesAsync(request).get();
      System.out.println("Restored backup files to volume: " + name);
    }
  }
}
// [END netapp_v1_netapp_restore_backup_files]