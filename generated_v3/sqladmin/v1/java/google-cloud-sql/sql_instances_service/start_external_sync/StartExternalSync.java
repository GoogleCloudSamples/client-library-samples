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

package com.google.cloud.sql.v1;

// [START sqladmin_v1_sqlinstancesservice_start_external_sync]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlInstancesStartExternalSyncRequest;
import com.google.cloud.sql.v1.SqlInstancesVerifyExternalSyncSettingsRequest.ExternalSyncMode;
import java.io.IOException;

public class StartExternalSync {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    startExternalSync(projectId, instanceId);
  }

  // Starts synchronization of a Cloud SQL replica from an external primary database.
  public static void startExternalSync(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings = SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesStartExternalSyncRequest request =
          SqlInstancesStartExternalSyncRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setSyncMode(ExternalSyncMode.ONLINE)
              .build();

      Operation operation = client.startExternalSync(request);

      System.out.printf(
          "External sync started for instance %s. Operation ID: %s, status: %s%n",
          instanceId,
          operation.getName(),
          operation.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_start_external_sync]