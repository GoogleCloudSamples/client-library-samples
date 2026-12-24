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

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtabletableadmin_copy_backup]
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.models.Backup;
import com.google.cloud.bigtable.admin.v2.models.CopyBackupRequest;
import org.threeten.bp.Instant;
import org.threeten.bp.temporal.ChronoUnit;

public class CopyBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String clusterId = "example-cluster-id";
    String backupId = "example-backup-id";
    String sourceBackup =
        "projects/example-project-id/instances/example-instance-id/clusters/example-cluster-id/backups/example-source-backup";
    copyBackup(projectId, instanceId, clusterId, backupId, sourceBackup);
  }

  public static void copyBackup(
      String projectId,
      String instanceId,
      String clusterId,
      String backupId,
      String sourceBackup)
      throws Exception {
    String[] parts = sourceBackup.split("/");
    if (parts.length != 8) {
      throw new IllegalArgumentException("Invalid source backup resource name: " + sourceBackup);
    }
    String sourceProjectId = parts[1];
    String sourceInstanceId = parts[3];
    String sourceClusterId = parts[5];
    String sourceBackupId = parts[7];

    try (BigtableTableAdminClient client = BigtableTableAdminClient.create(projectId, instanceId)) {
      Instant expireTime = Instant.now().plus(8, ChronoUnit.HOURS);

      CopyBackupRequest request =
          CopyBackupRequest.of(sourceClusterId, sourceBackupId)
              .setSourceInstance(sourceProjectId, sourceInstanceId)
              .setDestination(clusterId, backupId)
              .setExpireTime(expireTime);

      Backup response = client.copyBackupAsync(request).get();
      System.out.println("Copied backup ID: " + response.getId());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_copy_backup]