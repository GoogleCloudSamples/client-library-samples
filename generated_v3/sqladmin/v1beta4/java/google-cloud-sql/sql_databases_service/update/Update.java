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

// [START sqladmin_v1beta4_sqldatabasesservice_update]
import com.google.cloud.sql.v1beta4.Database;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlDatabasesGetRequest;
import com.google.cloud.sql.v1beta4.SqlDatabasesServiceClient;
import com.google.cloud.sql.v1beta4.SqlDatabasesServiceSettings;
import com.google.cloud.sql.v1beta4.SqlDatabasesUpdateRequest;
import java.io.IOException;

public class Update {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String databaseId = "example-database-id";
    update(projectId, instanceId, databaseId);
  }

  public static void update(String projectId, String instanceId, String databaseId)
      throws IOException {
    try (SqlDatabasesServiceClient client =
        SqlDatabasesServiceClient.create(
            SqlDatabasesServiceSettings.newHttpJsonBuilder().build())) {
      // Retrieve the existing database to preserve existing settings and etag
      SqlDatabasesGetRequest getRequest =
          SqlDatabasesGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setDatabase(databaseId)
              .build();
      Database existingDatabase = client.get(getRequest);

      // Modify mutable fields on the database resource
      Database body =
          existingDatabase.toBuilder()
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

      Operation response = client.update(request);
      System.out.println("Operation name: " + response.getName());
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqldatabasesservice_update]