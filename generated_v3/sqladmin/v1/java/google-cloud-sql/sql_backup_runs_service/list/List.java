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

package com.google.cloud.sqladmin.v1;

// [START sqladmin_v1_sqlbackuprunsservice_list]
import com.google.cloud.sql.v1.BackupRun;
import com.google.cloud.sql.v1.BackupRunsListResponse;
import com.google.cloud.sql.v1.SqlBackupRunsListRequest;
import com.google.cloud.sql.v1.SqlBackupRunsServiceClient;
import com.google.cloud.sql.v1.SqlBackupRunsServiceSettings;
import java.io.IOException;
import java.time.Instant;

public class List {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    list(projectId, instanceId);
  }

  // Lists backup runs for a Cloud SQL instance.
  public static void list(String projectId, String instanceId) throws IOException {
    // Initialize the client with Application Default Credentials (ADC) and HTTP/JSON transport.
    SqlBackupRunsServiceSettings settings =
        SqlBackupRunsServiceSettings.newHttpJsonBuilder().build();
    try (SqlBackupRunsServiceClient client = SqlBackupRunsServiceClient.create(settings)) {
      SqlBackupRunsListRequest request =
          SqlBackupRunsListRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      BackupRunsListResponse response = client.list(request);
      for (BackupRun backupRun : response.getItemsList()) {
        String startTime =
            backupRun.hasStartTime()
                ? Instant.ofEpochSecond(
                        backupRun.getStartTime().getSeconds(),
                        backupRun.getStartTime().getNanos())
                    .toString()
                : "N/A";
        System.out.println("Backup run ID: " + backupRun.getId());
        System.out.println("Start time: " + startTime);
        System.out.println("Status: " + backupRun.getStatus());
        System.out.println("Type: " + backupRun.getType());
      }
    }
  }
}
// [END sqladmin_v1_sqlbackuprunsservice_list]