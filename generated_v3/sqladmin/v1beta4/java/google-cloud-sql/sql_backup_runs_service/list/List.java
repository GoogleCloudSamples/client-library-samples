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

package com.google.cloud.sqladmin.v1beta4;

// [START sqladmin_v1beta4_sqlbackuprunsservice_list]
import com.google.cloud.sql.v1beta4.BackupRun;
import com.google.cloud.sql.v1beta4.BackupRunsListResponse;
import com.google.cloud.sql.v1beta4.SqlBackupRunsListRequest;
import com.google.cloud.sql.v1beta4.SqlBackupRunsServiceClient;
import com.google.cloud.sql.v1beta4.SqlBackupRunsServiceSettings;
import java.io.IOException;

public class List {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    list(projectId, instanceId);
  }

  /** Lists backup runs for a Cloud SQL instance. */
  public static void list(String projectId, String instanceId) throws IOException {
    // Initialize the HTTP/JSON client using Application Default Credentials
    SqlBackupRunsServiceSettings settings =
        SqlBackupRunsServiceSettings.newHttpJsonBuilder().build();
    try (SqlBackupRunsServiceClient client = SqlBackupRunsServiceClient.create(settings)) {
      SqlBackupRunsListRequest request =
          SqlBackupRunsListRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      // Retrieve and print each backup run for the specified instance
      BackupRunsListResponse response = client.list(request);
      for (BackupRun backupRun : response.getItemsList()) {
        System.out.printf(
            "Backup Run ID: %d, Description: %s, Status: %s, Type: %s%n",
            backupRun.getId(),
            backupRun.getDescription(),
            backupRun.getStatus(),
            backupRun.getType());
      }
    }
  }
}
// [END sqladmin_v1beta4_sqlbackuprunsservice_list]