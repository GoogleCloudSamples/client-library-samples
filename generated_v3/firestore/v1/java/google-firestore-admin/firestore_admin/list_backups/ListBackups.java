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

// [START firestore_v1_firestoreadmin_backups_list]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.Backup;
import com.google.firestore.admin.v1.ListBackupsResponse;

public class ListBackups {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listBackups(projectId, locationId);
  }

  public static void listBackups(String projectId, String locationId) throws Exception {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListBackupsResponse response = client.listBackups(parent);
      System.out.println("Backups count: " + response.getBackupsCount());
      for (Backup backup : response.getBackupsList()) {
        System.out.println("Backup name: " + backup.getName());
        System.out.println("Database: " + backup.getDatabase());
        System.out.println("State: " + backup.getState());
      }
    }
  }
}
// [END firestore_v1_firestoreadmin_backups_list]