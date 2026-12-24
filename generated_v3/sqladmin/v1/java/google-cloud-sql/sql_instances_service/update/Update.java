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

// [START sqladmin_v1_sqlinstancesservice_update]
import com.google.cloud.sql.v1.DatabaseInstance;
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesGetRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlInstancesUpdateRequest;
import com.google.cloud.sql.v1.SqlOperationsGetRequest;
import com.google.cloud.sql.v1.SqlOperationsServiceClient;
import com.google.cloud.sql.v1.SqlOperationsServiceSettings;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class Update {

  public static void main(String[] args) throws IOException, InterruptedException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    update(projectId, instanceId);
  }

  /** Updates a Cloud SQL instance by adding a user label. */
  public static void update(String projectId, String instanceId)
      throws IOException, InterruptedException {
    try (SqlInstancesServiceClient client =
        SqlInstancesServiceClient.create(
            SqlInstancesServiceSettings.newHttpJsonBuilder().build())) {
      // Retrieve the current instance to preserve etag and settings_version
      SqlInstancesGetRequest getRequest =
          SqlInstancesGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();
      DatabaseInstance currentInstance = client.get(getRequest);

      // Modify mutable settings while preserving existing configuration
      DatabaseInstance databaseInstance =
          currentInstance.toBuilder()
              .setSettings(
                  currentInstance.getSettings().toBuilder()
                      .putUserLabels("env", "staging")
                      .build())
              .build();

      SqlInstancesUpdateRequest updateRequest =
          SqlInstancesUpdateRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(databaseInstance)
              .build();

      // Wait for the long-running update operation to complete
      Operation operation = client.update(updateRequest);
      if (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
        try (SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(
                SqlOperationsServiceSettings.newHttpJsonBuilder().build())) {
          long deadline = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(10);
          while (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
            if (System.currentTimeMillis() > deadline) {
              throw new RuntimeException(
                  "Timed out waiting for operation: " + operation.getName());
            }
            Thread.sleep(5000);
            operation =
                operationsClient.get(
                    SqlOperationsGetRequest.newBuilder()
                        .setProject(projectId)
                        .setOperation(operation.getName())
                        .build());
          }
        }
      }
      if (operation.hasError() && operation.getError().getErrorsCount() > 0) {
        throw new RuntimeException(
            "Operation failed: " + operation.getError().getErrors(0).getMessage());
      }
      System.out.printf("Instance updated successfully. Operation name: %s%n", operation.getName());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_update]