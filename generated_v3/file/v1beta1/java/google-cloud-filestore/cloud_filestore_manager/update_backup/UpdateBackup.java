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

package com.google.cloud.filestore.v1beta1;

// [START file_v1beta1_cloudfilestoremanager_backup_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.filestore.v1beta1.Backup;
import com.google.cloud.filestore.v1beta1.BackupName;
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateBackup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupId = "example-backup-id";
    updateBackup(projectId, locationId, backupId);
  }

  public static void updateBackup(String projectId, String locationId, String backupId)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Backup backup =
          Backup.newBuilder()
              .setName(BackupName.of(projectId, locationId, backupId).toString())
              .setDescription("Updated description for the Filestore backup")
              .build();

      // Wait for the long-running operation to complete.
      Backup response = client.updateBackupAsync(backup, updateMask).get();

      System.out.println("Updated backup: " + response.getName());
      System.out.println("Backup description: " + response.getDescription());
      System.out.println("Backup state: " + response.getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the backup exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateBackup request failed for backup "
              + backupId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the backup exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: UpdateBackup operation failed for backup "
                + backupId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: UpdateBackup operation failed for backup "
                + backupId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: UpdateBackup operation was interrupted for backup "
              + backupId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CloudFilestoreManagerClient: " + e.getMessage());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_backup_update]