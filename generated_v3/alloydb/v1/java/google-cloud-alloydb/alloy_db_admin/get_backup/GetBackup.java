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

package com.google.cloud.alloydb.v1;

// [START alloydb_v1_alloydbadmin_backup_get]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.Backup;
import com.google.cloud.alloydb.v1.BackupName;
import java.io.IOException;

public class GetBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupId = "example-backup_id";
    getBackup(projectId, locationId, backupId);
  }

  public static void getBackup(String projectId, String locationId, String backupId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = BackupName.of(projectId, locationId, backupId).toString();
      Backup backup = client.getBackup(name);
      System.out.println("Backup name: " + backup.getName());
      System.out.println("Backup state: " + backup.getState());
    }
  }
}
// [END alloydb_v1_alloydbadmin_backup_get]