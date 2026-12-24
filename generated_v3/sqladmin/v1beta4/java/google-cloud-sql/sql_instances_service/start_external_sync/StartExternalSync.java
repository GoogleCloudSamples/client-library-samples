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

// [START sqladmin_v1beta4_sqlinstancesservice_start_external_sync]
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SqlInstancesStartExternalSyncRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesVerifyExternalSyncSettingsRequest;
import java.io.IOException;

public class StartExternalSync {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    startExternalSync(projectId, instanceId);
  }

  public static void startExternalSync(String projectId, String instanceId) throws IOException {
    // Initialize the Cloud SQL Admin client using HTTP/JSON transport with Application Default Credentials
    SqlInstancesServiceSettings settings = SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesVerifyExternalSyncSettingsRequest.ExternalSyncMode syncMode =
          SqlInstancesVerifyExternalSyncSettingsRequest.ExternalSyncMode.ONLINE;

      SqlInstancesStartExternalSyncRequest request =
          SqlInstancesStartExternalSyncRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setSyncMode(syncMode)
              .setSkipVerification(true)
              .build();

      Operation response = client.startExternalSync(request);
      System.out.println("Started external sync operation: " + response.getName());
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_start_external_sync]