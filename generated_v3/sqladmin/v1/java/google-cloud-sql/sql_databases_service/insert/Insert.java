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

package com.google.cloud.sqladmin.v1;

// [START sqladmin_v1_sqldatabasesservice_insert]
import com.google.cloud.sql.v1.Database;
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlDatabasesInsertRequest;
import com.google.cloud.sql.v1.SqlDatabasesServiceClient;
import com.google.cloud.sql.v1.SqlDatabasesServiceSettings;
import java.io.IOException;

public class Insert {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    insert(projectId, instanceId);
  }

  public static void insert(String projectId, String instanceId) throws IOException {
    try (SqlDatabasesServiceClient client =
        SqlDatabasesServiceClient.create(
            SqlDatabasesServiceSettings.newHttpJsonBuilder().build())) {
      // Character set and collation cannot be modified after database creation.
      Database database =
          Database.newBuilder()
              .setName("example-db")
              .setCharset("UTF8")
              .setCollation("en_US.UTF8")
              .build();

      SqlDatabasesInsertRequest request =
          SqlDatabasesInsertRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(database)
              .build();

      Operation response = client.insert(request);
      System.out.printf(
          "Database creation operation: %s, status: %s%n",
          response.getName(), response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqldatabasesservice_insert]