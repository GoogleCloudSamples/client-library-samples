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

// [START sqladmin_v1_sqlinstancesservice_switchover]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlInstancesSwitchoverRequest;
import java.io.IOException;

public class Switchover {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    switchover(projectId, instanceId);
  }

  /**
   * Switches over from a primary Cloud SQL instance to the specified read replica instance.
   *
   * @param projectId Google Cloud project ID.
   * @param instanceId Read replica instance ID to promote.
   * @throws IOException if the client fails to initialize.
   */
  public static void switchover(String projectId, String instanceId) throws IOException {
    // Initialize the client with HTTP/JSON transport using Application Default Credentials (ADC).
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesSwitchoverRequest request =
          SqlInstancesSwitchoverRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      // Initiate the switchover operation to promote the replica to the primary instance.
      Operation response = client.switchover(request);
      System.out.printf("Operation name: %s%n", response.getName());
      System.out.printf("Operation status: %s%n", response.getStatus());
      System.out.printf("Operation type: %s%n", response.getOperationType());
      System.out.printf("Target instance: %s%n", response.getTargetId());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_switchover]