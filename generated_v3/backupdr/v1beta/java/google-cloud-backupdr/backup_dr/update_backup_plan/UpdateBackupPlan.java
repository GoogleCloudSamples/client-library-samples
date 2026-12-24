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

// [START backupdr_v1beta_backupdr_backupplan_update]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupPlan;
import com.google.cloud.backupdr.v1beta.BackupPlanName;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateBackupPlan {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupPlanId = "example-backup-plan-id";
    updateBackupPlan(projectId, locationId, backupPlanId);
  }

  public static void updateBackupPlan(String projectId, String locationId, String backupPlanId)
      throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      // Define the fields to update to prevent clearing unmentioned fields.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      BackupPlan backupPlan =
          BackupPlan.newBuilder()
              .setName(BackupPlanName.of(projectId, locationId, backupPlanId).toString())
              .setDescription("Updated daily backup plan description")
              .build();

      // Initiate the asynchronous update and await completion.
      BackupPlan response =
          client.updateBackupPlanAsync(backupPlan, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated backup plan: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END backupdr_v1beta_backupdr_backupplan_update]