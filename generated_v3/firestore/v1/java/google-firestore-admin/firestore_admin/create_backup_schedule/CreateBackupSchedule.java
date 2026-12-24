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

// [START firestore_v1_firestoreadmin_backupschedule_create]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.BackupSchedule;
import com.google.firestore.admin.v1.DailyRecurrence;
import com.google.protobuf.Duration;

public class CreateBackupSchedule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    createBackupSchedule(projectId, databaseId);
  }

  public static void createBackupSchedule(String projectId, String databaseId) throws Exception {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String parent = String.format("projects/%s/databases/%s", projectId, databaseId);
      BackupSchedule backupSchedule =
          BackupSchedule.newBuilder()
              .setRetention(Duration.newBuilder().setSeconds(604800).build())
              .setDailyRecurrence(DailyRecurrence.newBuilder().build())
              .build();

      BackupSchedule response = client.createBackupSchedule(parent, backupSchedule);
      System.out.println("Created backup schedule: " + response.getName());
    }
  }
}
// [END firestore_v1_firestoreadmin_backupschedule_create]