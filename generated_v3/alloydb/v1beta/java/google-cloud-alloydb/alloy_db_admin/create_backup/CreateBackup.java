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

// [START alloydb_v1beta_alloydbadmin_backup_create]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.Backup;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.LocationName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateBackup {

  public static void main(String[] args) throws Exception {
    String backupId = "example-backup_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    createBackup(backupId, projectId, locationId, clusterId);
  }

  public static void createBackup(
      String backupId, String projectId, String locationId, String clusterId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      Backup backup =
          Backup.newBuilder()
              .setClusterName(ClusterName.of(projectId, locationId, clusterId).toString())
              .build();

      // CreateBackup is a long-running operation; get() waits for completion.
      Backup response = client.createBackupAsync(parent, backup, backupId).get();
      System.out.println("Created backup: " + response.getName());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_backup_create]