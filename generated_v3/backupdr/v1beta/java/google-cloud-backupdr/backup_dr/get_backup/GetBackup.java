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

// [START backupdr_v1beta_backupdr_backup_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.backupdr.v1beta.Backup;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import java.io.IOException;

public class GetBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupVaultId = "example-backup_vault_id";
    String dataSourceId = "example-data_source_id";
    String backupId = "example-backup_id";
    getBackup(projectId, locationId, backupVaultId, dataSourceId, backupId);
  }

  public static void getBackup(
      String projectId,
      String locationId,
      String backupVaultId,
      String dataSourceId,
      String backupId)
      throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/backupVaults/%s/dataSources/%s/backups/%s",
              projectId, locationId, backupVaultId, dataSourceId, backupId);

      Backup backup = client.getBackup(name);
      System.out.println("Retrieved backup: " + backup.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetBackup request failed for backup %s in project %s and location %s: %s",
              backupId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END backupdr_v1beta_backupdr_backup_get]