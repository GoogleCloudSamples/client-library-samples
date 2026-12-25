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

package com.google.cloud.backupdr.v1beta;

// [START backupdr_v1beta_backupdr_backupvaults_list]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupVault;
import java.io.IOException;

public class ListBackupVaults {

  public static void main(String[] args) throws IOException {
    // Replace these variables before running the sample.
    String projectId = "example-project-id";
    // Specify a valid Google Cloud region such as 'us-central1', or '-' to retrieve vaults across all locations.
    String locationId = "us-central1";
    listBackupVaults(projectId, locationId);
  }

  // Lists backup vaults in a specified project and location.
  public static void listBackupVaults(String projectId, String locationId) throws IOException {
    try (BackupDRClient client = BackupDRClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (BackupVault backupVault : client.listBackupVaults(parent).iterateAll()) {
        System.out.printf("Backup Vault Name: %s%n", backupVault.getName());
        System.out.printf("Description: %s%n", backupVault.getDescription());
      }
    }
  }
}
// [END backupdr_v1beta_backupdr_backupvaults_list]