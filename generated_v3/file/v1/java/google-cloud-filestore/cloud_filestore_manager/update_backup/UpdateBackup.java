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

// [START file_v1_cloudfilestoremanager_backup_update]
import com.google.cloud.filestore.v1.Backup;
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateBackup {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String backupId = "example-backup-id";
    updateBackup(projectId, locationId, backupId);
  }

  public static void updateBackup(String projectId, String locationId, String backupId)
      throws IOException, ExecutionException, InterruptedException {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Backup backup =
          Backup.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/backups/%s", projectId, locationId, backupId))
              .setDescription("Updated backup description")
              .build();

      Backup response = client.updateBackupAsync(backup, updateMask).get();
      System.out.println("Updated backup: " + response.getName());
    }
  }
}
// [END file_v1_cloudfilestoremanager_backup_update]