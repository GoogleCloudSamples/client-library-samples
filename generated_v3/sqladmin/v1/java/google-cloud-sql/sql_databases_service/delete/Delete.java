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

// [START sqladmin_v1_sqldatabasesservice_delete]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlDatabasesDeleteRequest;
import com.google.cloud.sql.v1.SqlDatabasesServiceClient;
import com.google.cloud.sql.v1.SqlDatabasesServiceSettings;
import java.io.IOException;

public class Delete {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String databaseId = "example-database-id";
    delete(projectId, instanceId, databaseId);
  }

  /** Deletes a database from a Cloud SQL instance. */
  public static void delete(String projectId, String instanceId, String databaseId)
      throws IOException {
    // Initialize the client. Reusing the client across multiple requests is recommended.
    SqlDatabasesServiceSettings settings =
        SqlDatabasesServiceSettings.newHttpJsonBuilder().build();
    try (SqlDatabasesServiceClient client = SqlDatabasesServiceClient.create(settings)) {
      SqlDatabasesDeleteRequest request =
          SqlDatabasesDeleteRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setDatabase(databaseId)
              .build();

      Operation response = client.delete(request);
      System.out.println("Database deletion operation initiated.");
      System.out.println("Operation Name: " + response.getName());
      System.out.println("Operation Status: " + response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqldatabasesservice_delete]