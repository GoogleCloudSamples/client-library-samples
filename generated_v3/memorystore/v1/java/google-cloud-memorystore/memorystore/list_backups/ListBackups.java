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

package com.google.cloud.memorystore.v1;

// [START memorystore_v1_memorystore_backups_list]
import com.google.cloud.memorystore.v1.Backup;
import com.google.cloud.memorystore.v1.BackupCollectionName;
import com.google.cloud.memorystore.v1.ListBackupsRequest;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import java.io.IOException;

public class ListBackups {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupCollectionId = "example-backup_collection_id";
    listBackups(projectId, locationId, backupCollectionId);
  }

  public static void listBackups(String projectId, String locationId, String backupCollectionId)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String parent =
          BackupCollectionName.of(projectId, locationId, backupCollectionId).toString();
      ListBackupsRequest request = ListBackupsRequest.newBuilder().setParent(parent).build();

      for (Backup backup : client.listBackups(request).iterateAll()) {
        System.out.println("Backup: " + backup.getName());
      }
    }
  }
}
// [END memorystore_v1_memorystore_backups_list]