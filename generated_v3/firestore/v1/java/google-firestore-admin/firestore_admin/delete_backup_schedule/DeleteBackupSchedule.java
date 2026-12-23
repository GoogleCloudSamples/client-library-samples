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

// [START firestore_v1_firestoreadmin_backupschedule_delete]
public class DeleteBackupSchedule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    String backupScheduleId = "example-backup-schedule-id";
    deleteBackupSchedule(projectId, databaseId, backupScheduleId);
  }

  /** Deletes a Firestore backup schedule. */
  public static void deleteBackupSchedule(
      String projectId, String databaseId, String backupScheduleId) throws Exception {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String name =
          String.format(
              "projects/%s/databases/%s/backupSchedules/%s",
              projectId, databaseId, backupScheduleId);

      client.deleteBackupSchedule(name);
      System.out.println("Deleted backup schedule: " + name);
    }
  }
}
// [END firestore_v1_firestoreadmin_backupschedule_delete]