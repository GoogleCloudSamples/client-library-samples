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

// [START netapp_v1_netapp_backup_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.netapp.v1.Backup;
import com.google.cloud.netapp.v1.BackupVaultName;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.NetAppSettings;
import com.google.cloud.netapp.v1.VolumeName;
import java.time.Duration;

public class CreateBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupVaultId = "example-backup-vault-id";
    String backupId = "example-backup-id";
    String volumeId = "example-volume-id";
    createBackup(projectId, locationId, backupVaultId, backupId, volumeId);
  }

  public static void createBackup(
      String projectId,
      String locationId,
      String backupVaultId,
      String backupId,
      String volumeId)
      throws Exception {
    NetAppSettings.Builder settingsBuilder = NetAppSettings.newBuilder();
    settingsBuilder
        .createBackupOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(20))
                    .build()));

    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (NetAppClient client = NetAppClient.create(settingsBuilder.build())) {
      String parent = BackupVaultName.of(projectId, locationId, backupVaultId).toString();
      Backup backup =
          Backup.newBuilder()
              .setSourceVolume(VolumeName.of(projectId, locationId, volumeId).toString())
              .setDescription("NetApp volume backup")
              .build();

      Backup response = client.createBackupAsync(parent, backup, backupId).get();
      System.out.println("Backup created: " + response.getName());
    }
  }
}
// [END netapp_v1_netapp_backup_create]