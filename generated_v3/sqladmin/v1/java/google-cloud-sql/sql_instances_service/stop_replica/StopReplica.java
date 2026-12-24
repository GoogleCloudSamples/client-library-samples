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

// [START sqladmin_v1_sqlinstancesservice_stop_replica]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlInstancesStopReplicaRequest;
import com.google.cloud.sql.v1.SqlOperationsGetRequest;
import com.google.cloud.sql.v1.SqlOperationsServiceClient;
import com.google.cloud.sql.v1.SqlOperationsServiceSettings;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class StopReplica {

  public static void main(String[] args) throws IOException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "";
    String instanceId = "example-instance-id";
    stopReplica(projectId, locationId, instanceId);
  }

  // Stops replication on an existing Cloud SQL read replica instance and waits for completion.
  public static void stopReplica(String projectId, String locationId, String instanceId)
      throws IOException, InterruptedException {
    SqlInstancesServiceSettings.Builder instancesSettingsBuilder =
        SqlInstancesServiceSettings.newHttpJsonBuilder();
    SqlOperationsServiceSettings.Builder operationsSettingsBuilder =
        SqlOperationsServiceSettings.newHttpJsonBuilder();

    if (locationId != null && !locationId.isEmpty()) {
      String endpoint = String.format("%s-sqladmin.googleapis.com:443", locationId);
      instancesSettingsBuilder.setEndpoint(endpoint);
      operationsSettingsBuilder.setEndpoint(endpoint);
    }

    try (SqlInstancesServiceClient client =
            SqlInstancesServiceClient.create(instancesSettingsBuilder.build());
        SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(operationsSettingsBuilder.build())) {

      SqlInstancesStopReplicaRequest request =
          SqlInstancesStopReplicaRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      Operation operation = client.stopReplica(request);
      System.out.printf("Stop replica operation started: %s%n", operation.getName());

      // Poll until the operation completes.
      while (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
        TimeUnit.SECONDS.sleep(5);
        SqlOperationsGetRequest getRequest =
            SqlOperationsGetRequest.newBuilder()
                .setProject(projectId)
                .setOperation(operation.getName())
                .build();
        operation = operationsClient.get(getRequest);
      }

      System.out.printf("Operation completed with status: %s%n", operation.getStatus());
      System.out.printf("Stopped replica for instance: %s%n", instanceId);
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_stop_replica]