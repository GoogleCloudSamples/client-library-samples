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

package com.google.cloud.backupdr.v1beta;

// [START backupdr_v1beta_backupdr_backupvault_update]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupVault;
import com.google.cloud.backupdr.v1beta.BackupVaultName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateBackupVault {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupVaultId = "example-backup-vault-id";
    updateBackupVault(projectId, locationId, backupVaultId);
  }

  public static void updateBackupVault(String projectId, String locationId, String backupVaultId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (BackupDRClient client = BackupDRClient.create()) {
      BackupVault backupVault =
          BackupVault.newBuilder()
              .setName(BackupVaultName.of(projectId, locationId, backupVaultId).toString())
              .setDescription("Updated Backup Vault description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Initiate the update request and wait for the long-running operation to complete.
      BackupVault response =
          client.updateBackupVaultAsync(backupVault, updateMask).get(10, TimeUnit.MINUTES);

      System.out.println("Updated Backup Vault: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END backupdr_v1beta_backupdr_backupvault_update]