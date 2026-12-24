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

// [START backupdr_v1beta_backupdr_datasource_update]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.DataSource;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateDataSource {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupVaultId = "example-backup-vault-id";
    String dataSourceId = "example-data-source-id";
    updateDataSource(projectId, locationId, backupVaultId, dataSourceId);
  }

  public static void updateDataSource(
      String projectId, String locationId, String backupVaultId, String dataSourceId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (BackupDRClient client = BackupDRClient.create()) {
      String dataSourcePath =
          String.format(
              "projects/%s/locations/%s/backupVaults/%s/dataSources/%s",
              projectId, locationId, backupVaultId, dataSourceId);

      DataSource dataSource =
          DataSource.newBuilder()
              .setName(dataSourcePath)
              .putLabels("env", "prod")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      // UpdateDataSource is a long-running operation; wait for it to complete.
      DataSource response =
          client.updateDataSourceAsync(dataSource, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated DataSource: " + response.getName());
    }
  }
}
// [END backupdr_v1beta_backupdr_datasource_update]