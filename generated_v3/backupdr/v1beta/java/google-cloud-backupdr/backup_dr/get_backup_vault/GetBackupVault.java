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

// [START backupdr_v1beta_backupdr_backupvault_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupVault;
import com.google.cloud.backupdr.v1beta.BackupVaultName;

public class GetBackupVault {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String backupVaultId = "example-backup-vault-id";
    getBackupVault(projectId, locationId, backupVaultId);
  }

  public static void getBackupVault(String projectId, String locationId, String backupVaultId)
      throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      String name = BackupVaultName.of(projectId, locationId, backupVaultId).toString();

      BackupVault backupVault = client.getBackupVault(name);
      System.out.println("Retrieved backup vault: " + backupVault.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetBackupVault request failed for backup vault %s in location %s and project %s: %s",
              backupVaultId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END backupdr_v1beta_backupdr_backupvault_get]