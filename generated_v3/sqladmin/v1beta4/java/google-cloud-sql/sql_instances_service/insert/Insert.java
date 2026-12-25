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

// [START sqladmin_v1beta4_sqlinstancesservice_insert]
import com.google.cloud.sql.v1beta4.DatabaseInstance;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.Settings;
import com.google.cloud.sql.v1beta4.SqlDatabaseVersion;
import com.google.cloud.sql.v1beta4.SqlInstancesInsertRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SqlOperationsGetRequest;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceClient;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceSettings;
import java.util.concurrent.TimeUnit;

public class Insert {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    insert(projectId, instanceId);
  }

  /** Creates a Cloud SQL instance and waits for the operation to complete. */
  public static void insert(String projectId, String instanceId) throws Exception {
    SqlInstancesServiceSettings instancesSettings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    SqlOperationsServiceSettings operationsSettings =
        SqlOperationsServiceSettings.newHttpJsonBuilder().build();

    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(instancesSettings);
        SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(operationsSettings)) {
      Settings settings = Settings.newBuilder().setTier("db-custom-2-7680").build();

      DatabaseInstance body =
          DatabaseInstance.newBuilder()
              .setName(instanceId)
              .setRegion("us-central1")
              .setDatabaseVersion(SqlDatabaseVersion.POSTGRES_15)
              .setSettings(settings)
              .build();

      SqlInstancesInsertRequest request =
          SqlInstancesInsertRequest.newBuilder().setProject(projectId).setBody(body).build();

      Operation operation = client.insert(request);
      long deadline = System.nanoTime() + TimeUnit.MINUTES.toNanos(15);
      while (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
        if (System.nanoTime() > deadline) {
          throw new RuntimeException(
              "Timed out waiting for Cloud SQL instance creation operation: "
                  + operation.getName());
        }
        Thread.sleep(5000);
        operation =
            operationsClient.get(
                SqlOperationsGetRequest.newBuilder()
                    .setProject(projectId)
                    .setOperation(operation.getName())
                    .build());
      }

      if (operation.hasError()) {
        throw new RuntimeException(
            "Cloud SQL instance creation failed: " + operation.getError());
      }

      System.out.printf("Resource ID: %s%n", instanceId);
      System.out.printf("Database Version: %s%n", body.getDatabaseVersion());
      System.out.printf("Region: %s%n", body.getRegion());
      System.out.printf("Status: %s%n", operation.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_insert]