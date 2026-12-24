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

package com.google.cloud.memorystore.v1beta;

// [START memorystore_v1beta_memorystore_export_backup]
import com.google.cloud.memorystore.v1beta.Backup;
import com.google.cloud.memorystore.v1beta.ExportBackupRequest;
import com.google.cloud.memorystore.v1beta.MemorystoreClient;
import java.util.concurrent.TimeUnit;

public class ExportBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupCollectionId = "example-backup-collection-id";
    String backupId = "example-backup-id";
    String gcsBucket = "example-gcs-bucket";
    exportBackup(projectId, locationId, backupCollectionId, backupId, gcsBucket);
  }

  public static void exportBackup(
      String projectId,
      String locationId,
      String backupCollectionId,
      String backupId,
      String gcsBucket)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/backupCollections/%s/backups/%s",
              projectId, locationId, backupCollectionId, backupId);

      ExportBackupRequest request =
          ExportBackupRequest.newBuilder()
              .setName(name)
              .setGcsBucket(gcsBucket)
              .build();

      Backup response = client.exportBackupAsync(request).get(15, TimeUnit.MINUTES);
      System.out.println("Exported backup: " + response.getName());
    }
  }
}
// [END memorystore_v1beta_memorystore_export_backup]