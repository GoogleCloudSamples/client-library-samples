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

// [START backupdr_v1_backupdr_backupplanassociation_update]
import com.google.cloud.backupdr.v1.BackupDRClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateBackupPlanAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupPlanAssociationId = "example-backup_plan_association_id";
    String backupPlanId = "example-backup_plan_id";
    updateBackupPlanAssociation(projectId, locationId, backupPlanAssociationId, backupPlanId);
  }

  public static void updateBackupPlanAssociation(
      String projectId, String locationId, String backupPlanAssociationId, String backupPlanId)
      throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      BackupPlanAssociation backupPlanAssociation =
          BackupPlanAssociation.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/backupPlanAssociations/%s",
                      projectId, locationId, backupPlanAssociationId))
              .setBackupPlan(
                  String.format(
                      "projects/%s/locations/%s/backupPlans/%s",
                      projectId, locationId, backupPlanId))
              .build();

      // Only backup_plan is currently mutable for BackupPlanAssociation updates.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("backup_plan").build();

      // Initiate the long-running operation and wait for its completion.
      BackupPlanAssociation response =
          client.updateBackupPlanAssociationAsync(backupPlanAssociation, updateMask).get();

      System.out.println("Updated backup plan association: " + response.getName());
    }
  }
}
// [END backupdr_v1_backupdr_backupplanassociation_update]