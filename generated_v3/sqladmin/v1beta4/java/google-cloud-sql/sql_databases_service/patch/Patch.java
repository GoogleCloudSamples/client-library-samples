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

// [START sqladmin_v1beta4_sqldatabasesservice_patch]
import com.google.cloud.sql.v1beta4.Database;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlDatabasesServiceClient;
import com.google.cloud.sql.v1beta4.SqlDatabasesServiceSettings;
import com.google.cloud.sql.v1beta4.SqlDatabasesUpdateRequest;
import com.google.cloud.sql.v1beta4.SqlOperationsGetRequest;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceClient;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceSettings;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Patch {

  public static void main(String[] args)
      throws IOException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String databaseId = "example-database-id";
    patch(projectId, instanceId, databaseId);
  }

  /** Updates the charset and collation of a Cloud SQL database. */
  public static void patch(String projectId, String instanceId, String databaseId)
      throws IOException, InterruptedException, TimeoutException {
    try (SqlDatabasesServiceClient client =
            SqlDatabasesServiceClient.create(
                SqlDatabasesServiceSettings.newHttpJsonBuilder().build());
        SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(
                SqlOperationsServiceSettings.newHttpJsonBuilder().build())) {
      Database body =
          Database.newBuilder()
              .setCharset("utf8mb4")
              .setCollation("utf8mb4_general_ci")
              .build();

      SqlDatabasesUpdateRequest request =
          SqlDatabasesUpdateRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setDatabase(databaseId)
              .setBody(body)
              .build();

      Operation operation = client.patch(request);

      // Cloud SQL operations run asynchronously; poll until the operation finishes.
      long timeoutMillis = TimeUnit.MINUTES.toMillis(3);
      long startTime = System.currentTimeMillis();
      while (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
        if (System.currentTimeMillis() - startTime > timeoutMillis) {
          throw new TimeoutException("Timed out waiting for database patch operation to complete.");
        }
        TimeUnit.SECONDS.sleep(2);
        operation =
            operationsClient.get(
                SqlOperationsGetRequest.newBuilder()
                    .setProject(projectId)
                    .setOperation(operation.getName())
                    .build());
      }

      if (operation.hasError()) {
        String errorMessage =
            operation.getError().getErrorsCount() > 0
                ? operation.getError().getErrors(0).getMessage()
                : "Unknown error occurred during database patch operation.";
        throw new IllegalStateException("Database patch operation failed: " + errorMessage);
      }

      System.out.printf("Patched database %s in instance %s.%n", databaseId, instanceId);
    }
  }
}
// [END sqladmin_v1beta4_sqldatabasesservice_patch]