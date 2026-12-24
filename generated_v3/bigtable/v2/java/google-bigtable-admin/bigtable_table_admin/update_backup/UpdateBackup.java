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

// [START bigtable_v2_bigtabletableadmin_backup_update]
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.models.Backup;
import com.google.cloud.bigtable.admin.v2.models.UpdateBackupRequest;
import org.threeten.bp.Instant;
import org.threeten.bp.temporal.ChronoUnit;

public class UpdateBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String clusterId = "example-cluster-id";
    String backupId = "example-backup-id";
    updateBackup(projectId, instanceId, clusterId, backupId);
  }

  /** Updates the expiration time of an existing Cloud Bigtable backup. */
  public static void updateBackup(
      String projectId, String instanceId, String clusterId, String backupId) throws Exception {
    try (BigtableTableAdminClient client = BigtableTableAdminClient.create(projectId, instanceId)) {
      // Extend the expiration timestamp within the allowed range (at most 90 days from creation).
      Instant expireTime = Instant.now().plus(7, ChronoUnit.DAYS);

      UpdateBackupRequest request =
          UpdateBackupRequest.of(clusterId, backupId).setExpireTime(expireTime);

      Backup response = client.updateBackup(request);
      System.out.println("Backup ID: " + response.getId());
      System.out.println("Expiration Time: " + response.getExpireTime());
      System.out.println("Start Time: " + response.getStartTime());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_backup_update]