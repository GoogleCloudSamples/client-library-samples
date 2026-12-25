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

// [START sqladmin_v1_sqlinstancesservice_start_replica]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlInstancesStartReplicaRequest;
import java.io.IOException;

public class StartReplica {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    startReplica(projectId, instanceId);
  }

  // Starts Cloud SQL replication for an existing read replica instance.
  public static void startReplica(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesStartReplicaRequest request =
          SqlInstancesStartReplicaRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      Operation response = client.startReplica(request);
      System.out.printf("Replica start operation initiated: %s%n", response.getName());
      System.out.printf("Current operation status: %s%n", response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_start_replica]