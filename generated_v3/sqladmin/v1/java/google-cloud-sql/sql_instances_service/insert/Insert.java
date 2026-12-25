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

// [START sqladmin_v1_sqlinstancesservice_insert]
import com.google.cloud.sql.v1.DatabaseInstance;
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.Settings;
import com.google.cloud.sql.v1.SqlDatabaseVersion;
import com.google.cloud.sql.v1.SqlInstancesInsertRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlOperationsGetRequest;
import com.google.cloud.sql.v1.SqlOperationsServiceClient;
import com.google.cloud.sql.v1.SqlOperationsServiceSettings;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Insert {

  public static void main(String[] args)
      throws IOException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    insert(projectId, instanceId);
  }

  public static void insert(String projectId, String instanceId)
      throws IOException, InterruptedException, TimeoutException {
    try (SqlInstancesServiceClient client =
            SqlInstancesServiceClient.create(
                SqlInstancesServiceSettings.newHttpJsonBuilder().build());
        SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(
                SqlOperationsServiceSettings.newHttpJsonBuilder().build())) {
      // Configure database instance properties and machine tier
      DatabaseInstance body =
          DatabaseInstance.newBuilder()
              .setName(instanceId)
              .setDatabaseVersion(SqlDatabaseVersion.MYSQL_8_0)
              .setRegion("us-central1")
              .setSettings(Settings.newBuilder().setTier("db-f1-micro").build())
              .build();

      SqlInstancesInsertRequest request =
          SqlInstancesInsertRequest.newBuilder()
              .setProject(projectId)
              .setBody(body)
              .build();

      // Cloud SQL instance creation is a long-running operation
      Operation response = client.insert(request);
      long deadline = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(15);
      while (response.getStatus() != Operation.SqlOperationStatus.DONE) {
        if (System.currentTimeMillis() > deadline) {
          throw new TimeoutException(
              "Timed out waiting for operation " + response.getName());
        }
        Thread.sleep(5000);
        response =
            operationsClient.get(
                SqlOperationsGetRequest.newBuilder()
                    .setProject(projectId)
                    .setOperation(response.getName())
                    .build());
      }

      System.out.printf("Instance %s created successfully.%n", instanceId);
      System.out.printf("Operation name: %s%n", response.getName());
      System.out.printf("Operation status: %s%n", response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_insert]