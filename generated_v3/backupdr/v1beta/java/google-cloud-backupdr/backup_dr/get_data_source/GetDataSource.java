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

// [START backupdr_v1beta_backupdr_datasource_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.DataSource;
import com.google.cloud.backupdr.v1beta.GetDataSourceRequest;
import java.io.IOException;

public class GetDataSource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupVaultId = "example-backup-vault-id";
    String dataSourceId = "example-data-source-id";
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
      DataSource response = client.getDataSource(request);

      System.out.println("Retrieved DataSource: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetDataSource request failed for data source %s in backup vault %s, location %s, project %s: %s",
              dataSourceId, backupVaultId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END backupdr_v1beta_backupdr_datasource_get]