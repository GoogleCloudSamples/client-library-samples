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

package com.google.cloud.backupdr.v1;

// [START backupdr_v1_backupdr_datasource_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.backupdr.v1.BackupDRClient;
import com.google.cloud.backupdr.v1.DataSource;
import com.google.cloud.backupdr.v1.GetDataSourceRequest;
import java.io.IOException;

public class GetDataSource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String backupVaultId = "example-backup_vault_id";
    String dataSourceId = "example-data_source_id";
    getDataSource(projectId, locationId, backupVaultId, dataSourceId);
  }

  public static void getDataSource(
      String projectId, String locationId, String backupVaultId, String dataSourceId)
      throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/backupVaults/%s/dataSources/%s",
              projectId, locationId, backupVaultId, dataSourceId);

      GetDataSourceRequest request = GetDataSourceRequest.newBuilder().setName(name).build();

      DataSource dataSource = client.getDataSource(request);
      System.out.println("Data source retrieved successfully: " + dataSource.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetDataSource request failed for data source %s in backup vault %s, location %s, project %s: %s",
              dataSourceId, backupVaultId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END backupdr_v1_backupdr_datasource_get]