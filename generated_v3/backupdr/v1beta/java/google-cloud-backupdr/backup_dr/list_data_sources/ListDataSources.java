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

// [START backupdr_v1beta_backupdr_datasources_list]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.DataSource;
import com.google.cloud.backupdr.v1beta.ListDataSourcesRequest;
import java.io.IOException;

public class ListDataSources {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupVaultId = "example-backup-vault-id";
    listDataSources(projectId, locationId, backupVaultId);
  }

  public static void listDataSources(String projectId, String locationId, String backupVaultId)
      throws IOException {
    // Initialize client that sends requests.
    try (BackupDRClient client = BackupDRClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/backupVaults/%s", projectId, locationId, backupVaultId);

      ListDataSourcesRequest request =
          ListDataSourcesRequest.newBuilder().setParent(parent).build();

      int count = 0;
      for (DataSource dataSource : client.listDataSources(request).iterateAll()) {
        System.out.println("Data source name: " + dataSource.getName());
        count++;
      }
      System.out.println("Listed " + count + " data source(s) in " + parent);
    }
  }
}
// [END backupdr_v1beta_backupdr_datasources_list]