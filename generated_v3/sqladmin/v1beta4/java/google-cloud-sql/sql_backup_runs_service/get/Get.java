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

package com.google.cloud.sql.v1beta4;

// [START sqladmin_v1beta4_sqlbackuprunsservice_get]
import com.google.cloud.sql.v1beta4.BackupRun;
import com.google.cloud.sql.v1beta4.SqlBackupRunsGetRequest;
import com.google.cloud.sql.v1beta4.SqlBackupRunsServiceClient;
import com.google.cloud.sql.v1beta4.SqlBackupRunsServiceSettings;
import java.io.IOException;

public class Get {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    long backupRunId = 123456789L;
    get(projectId, instanceId, backupRunId);
  }

  /**
   * Retrieves a backup run for a Cloud SQL instance.
   */
  public static void get(String projectId, String instanceId, long backupRunId) throws IOException {
    SqlBackupRunsServiceSettings settings =
        SqlBackupRunsServiceSettings.newHttpJsonBuilder().build();
    try (SqlBackupRunsServiceClient client = SqlBackupRunsServiceClient.create(settings)) {
      SqlBackupRunsGetRequest request =
          SqlBackupRunsGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setId(backupRunId)
              .build();

      BackupRun response = client.get(request);
      System.out.printf("Backup Run ID: %d%n", response.getId());
      System.out.printf("Status: %s%n", response.getStatus());
      System.out.printf("Type: %s%n", response.getType());
    }
  }
}
// [END sqladmin_v1beta4_sqlbackuprunsservice_get]