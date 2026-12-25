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

package com.google.cloud.memorystore.v1beta;

// [START memorystore_v1beta_memorystore_backup_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.memorystore.v1beta.Backup;
import com.google.cloud.memorystore.v1beta.BackupName;
import com.google.cloud.memorystore.v1beta.MemorystoreClient;
import java.io.IOException;

public class GetBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupCollectionId = "example-backup-collection-id";
    String backupId = "example-backup-id";
    getBackup(projectId, locationId, backupCollectionId, backupId);
  }

  public static void getBackup(
      String projectId, String locationId, String backupCollectionId, String backupId)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name =
          BackupName.of(projectId, locationId, backupCollectionId, backupId).toString();

      Backup backup = client.getBackup(name);

      System.out.println("Retrieved backup: " + backup.getName());
      System.out.println("Backup state: " + backup.getState());
      System.out.println("Backup create time: " + backup.getCreateTime());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the backup exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetBackup request failed for backup "
              + backupId
              + " in backup collection "
              + backupCollectionId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END memorystore_v1beta_memorystore_backup_get]