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

// [START alloydb_v1_alloydbadmin_backup_create]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.Backup;

public class CreateBackup {

  public static void main(String[] args) throws Exception {
    String backupId = "example-backup-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    createBackup(backupId, projectId, locationId, clusterId);
  }

  public static void createBackup(
      String backupId, String projectId, String locationId, String clusterId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Backup backup =
          Backup.newBuilder()
              .setClusterName(
                  String.format(
                      "projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId))
              .build();

      Backup response = client.createBackupAsync(parent, backup, backupId).get();
      System.out.println("Created backup: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbadmin_backup_create]