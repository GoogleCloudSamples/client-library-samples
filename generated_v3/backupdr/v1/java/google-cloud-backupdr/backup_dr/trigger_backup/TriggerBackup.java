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

package com.google.cloud.backupdr.v1;

// [START backupdr_v1_backupdr_trigger_backup]
import com.google.cloud.backupdr.v1.BackupDRClient;
import com.google.cloud.backupdr.v1.BackupPlanAssociation;
import com.google.cloud.backupdr.v1.TriggerBackupRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class TriggerBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupPlanAssociationId = "example-backup_plan_association_id";
    String ruleId = "example-rule_id";
    triggerBackup(projectId, locationId, backupPlanAssociationId, ruleId);
  }

  public static void triggerBackup(
      String projectId, String locationId, String backupPlanAssociationId, String ruleId)
      throws IOException, ExecutionException, InterruptedException {
    // Initialize client that will be closed when the block finishes.
    try (BackupDRClient client = BackupDRClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/backupPlanAssociations/%s",
              projectId, locationId, backupPlanAssociationId);

      TriggerBackupRequest request =
          TriggerBackupRequest.newBuilder().setName(name).setRuleId(ruleId).build();

      // TriggerBackup is a long-running operation; wait for it to complete.
      BackupPlanAssociation response = client.triggerBackupAsync(request).get();
      System.out.println("Backup triggered successfully for: " + response.getName());
    }
  }
}
// [END backupdr_v1_backupdr_trigger_backup]