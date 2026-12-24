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

package com.google.cloud.alloydb.v1beta;

// [START alloydb_v1beta_alloydbadmin_backup_get]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.Backup;
import com.google.cloud.alloydb.v1beta.BackupName;

public class GetBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String backupId = "example-backup-id";
    getBackup(projectId, locationId, backupId);
  }

  // Retrieves details of an existing AlloyDB backup.
  public static void getBackup(String projectId, String locationId, String backupId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = BackupName.of(projectId, locationId, backupId).toString();
      Backup backup = client.getBackup(name);

      System.out.println("Backup name: " + backup.getName());
      System.out.println("Backup state: " + backup.getState());
      System.out.println("Cluster name: " + backup.getClusterName());
      System.out.println("Create time: " + backup.getCreateTime());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_backup_get]