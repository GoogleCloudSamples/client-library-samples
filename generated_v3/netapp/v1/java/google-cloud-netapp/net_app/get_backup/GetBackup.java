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

// [START netapp_v1_netapp_backup_get]
import com.google.cloud.netapp.v1.Backup;
import com.google.cloud.netapp.v1.BackupName;
import com.google.cloud.netapp.v1.NetAppClient;
import java.io.IOException;

public class GetBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupVaultId = "example-backup_vault_id";
    String backupId = "example-backup_id";
    getBackup(projectId, locationId, backupVaultId, backupId);
  }

  public static void getBackup(
      String projectId, String locationId, String backupVaultId, String backupId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (NetAppClient client = NetAppClient.create()) {
      String name = BackupName.of(projectId, locationId, backupVaultId, backupId).toString();

      Backup backup = client.getBackup(name);

      System.out.println("Backup name: " + backup.getName());
      System.out.println("Backup state: " + backup.getState());
      System.out.println("Source volume: " + backup.getSourceVolume());
    }
  }
}
// [END netapp_v1_netapp_backup_get]