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

// [START firestore_v1_firestoreadmin_backupschedules_list]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.BackupSchedule;
import com.google.firestore.admin.v1.DatabaseName;
import java.io.IOException;

public class ListBackupSchedules {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    listBackupSchedules(projectId, databaseId);
  }

  public static void listBackupSchedules(String projectId, String databaseId) throws IOException {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String parent = DatabaseName.of(projectId, databaseId).toString();
      for (BackupSchedule backupSchedule :
          client.listBackupSchedules(parent).getBackupSchedulesList()) {
        System.out.println("Backup schedule: " + backupSchedule.getName());
      }
    }
  }
}
// [END firestore_v1_firestoreadmin_backupschedules_list]