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

package com.google.cloud.alloydb.v1alpha;

// [START alloydb_v1alpha_alloydbadmin_backup_create]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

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
      String parent = LocationName.of(projectId, locationId).toString();
      String clusterName = ClusterName.of(projectId, locationId, clusterId).toString();
      Backup backup =
          Backup.newBuilder()
              .setClusterName(clusterName)
              .setType(Backup.Type.ON_DEMAND)
              .build();

      Backup response = client.createBackupAsync(parent, backup, backupId).get();
      System.out.println("Backup created: " + response.getName());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_backup_create]