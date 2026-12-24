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

// [START firestore_v1_firestoreadmin_backupschedule_get]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.BackupSchedule;

public class GetBackupSchedule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    String backupScheduleId = "example-backup-schedule-id";
    getBackupSchedule(projectId, databaseId, backupScheduleId);
  }

  public static void getBackupSchedule(
      String projectId, String databaseId, String backupScheduleId) throws Exception {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String name =
          String.format(
              "projects/%s/databases/%s/backupSchedules/%s",
              projectId, databaseId, backupScheduleId);

      BackupSchedule backupSchedule = client.getBackupSchedule(name);
      System.out.println("Retrieved backup schedule: " + backupSchedule.getName());
    }
  }
}
// [END firestore_v1_firestoreadmin_backupschedule_get]