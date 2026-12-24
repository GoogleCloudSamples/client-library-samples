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

package com.google.cloud.firestore.v1;

// [START firestore_v1_firestoreadmin_backupschedule_update]
import com.google.firestore.admin.v1.BackupSchedule;
import com.google.protobuf.Duration;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateBackupSchedule {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    String backupScheduleId = "example-backup-schedule-id";
    updateBackupSchedule(projectId, databaseId, backupScheduleId);
  }

  public static void updateBackupSchedule(
      String projectId, String databaseId, String backupScheduleId) throws IOException {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String schedulePath =
          String.format(
              "projects/%s/databases/%s/backupSchedules/%s",
              projectId, databaseId, backupScheduleId);

      // Set the retention duration to 14 days (1,209,600 seconds)
      BackupSchedule backupSchedule =
          BackupSchedule.newBuilder()
              .setName(schedulePath)
              .setRetention(Duration.newBuilder().setSeconds(1209600L).build())
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("retention").build();

      BackupSchedule response = client.updateBackupSchedule(backupSchedule, updateMask);
      System.out.println("Updated backup schedule: " + response.getName());
    }
  }
}
// [END firestore_v1_firestoreadmin_backupschedule_update]