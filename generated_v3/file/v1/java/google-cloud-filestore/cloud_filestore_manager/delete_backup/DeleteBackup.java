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

package com.google.cloud.file.v1;

// [START file_v1_cloudfilestoremanager_backup_delete]
import com.google.cloud.filestore.v1.BackupName;
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteBackup {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String backupId = "example-backup-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    deleteBackup(backupId, projectId, locationId);
  }

  public static void deleteBackup(String backupId, String projectId, String locationId)
      throws IOException, ExecutionException, InterruptedException {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name = BackupName.of(projectId, locationId, backupId).toString();
      client.deleteBackupAsync(name).get();
      System.out.println("Backup deleted successfully: " + name);
    }
  }
}
// [END file_v1_cloudfilestoremanager_backup_delete]