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

// [START backupdr_v1beta_backupdr_backupplanassociation_delete]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupPlanAssociationName;
import java.util.concurrent.TimeUnit;

public class DeleteBackupPlanAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupPlanAssociationId = "example-backup-plan-association-id";
    deleteBackupPlanAssociation(projectId, locationId, backupPlanAssociationId);
  }

  public static void deleteBackupPlanAssociation(
      String projectId, String locationId, String backupPlanAssociationId) throws Exception {
    // Initialize the client to send requests.
    try (BackupDRClient client = BackupDRClient.create()) {
      String name =
          BackupPlanAssociationName.of(projectId, locationId, backupPlanAssociationId).toString();

      // DeleteBackupPlanAssociation is a long-running operation; wait for it to complete.
      client.deleteBackupPlanAssociationAsync(name).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted backup plan association: %s%n", name);
    }
  }
}
// [END backupdr_v1beta_backupdr_backupplanassociation_delete]