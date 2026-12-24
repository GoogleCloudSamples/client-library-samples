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

// [START netapp_v1_netapp_backup_delete]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.netapp.v1.BackupName;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.NetAppSettings;

import java.time.Duration;

public class DeleteBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupVaultId = "example-backup_vault_id";
    String backupId = "example-backup_id";
    deleteBackup(projectId, locationId, backupVaultId, backupId);
  }

  public static void deleteBackup(
      String projectId, String locationId, String backupVaultId, String backupId)
      throws Exception {
    NetAppSettings.Builder settingsBuilder = NetAppSettings.newBuilder();
    settingsBuilder
        .deleteBackupOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(30))
                    .setTotalTimeoutDuration(Duration.ofMinutes(15))
                    .build()));
    try (NetAppClient client = NetAppClient.create(settingsBuilder.build())) {
      String name = BackupName.of(projectId, locationId, backupVaultId, backupId).toString();
      // DeleteBackup is a long-running operation; wait for it to complete.
      client.deleteBackupAsync(name).get();
      System.out.println("Backup deleted: " + name);
    }
  }
}
// [END netapp_v1_netapp_backup_delete]