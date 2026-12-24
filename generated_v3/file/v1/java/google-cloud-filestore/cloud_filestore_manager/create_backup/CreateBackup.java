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

// [START file_v1_cloudfilestoremanager_backup_create]
import com.google.cloud.filestore.v1.Backup;
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateBackup {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String backupId = "example-backup-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String sourceInstance = "example-source-instance";
    createBackup(backupId, projectId, locationId, sourceInstance);
  }

  public static void createBackup(
      String backupId, String projectId, String locationId, String sourceInstance)
      throws IOException, ExecutionException, InterruptedException {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      Backup backup =
          Backup.newBuilder()
              .setSourceInstance(sourceInstance)
              .setSourceFileShare("vol1")
              .setDescription("Sample backup created via CloudFilestoreManager")
              .build();
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      // CreateBackup is a long-running operation; wait for the operation to complete.
      Backup response = client.createBackupAsync(parent, backup, backupId).get();
      System.out.println("Backup created: " + response.getName());
    }
  }
}
// [END file_v1_cloudfilestoremanager_backup_create]