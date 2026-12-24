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

// [START sqladmin_v1beta4_sqldatabasesservice_get]
import com.google.cloud.sql.v1beta4.Database;
import com.google.cloud.sql.v1beta4.SqlDatabasesGetRequest;
import com.google.cloud.sql.v1beta4.SqlDatabasesServiceClient;
import com.google.cloud.sql.v1beta4.SqlDatabasesServiceSettings;
import java.io.IOException;

public class Get {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String databaseId = "example-database-id";
    get(projectId, instanceId, databaseId);
  }

  /** Retrieves metadata for a database inside a Cloud SQL instance. */
  public static void get(String projectId, String instanceId, String databaseId)
      throws IOException {
    SqlDatabasesServiceSettings settings =
        SqlDatabasesServiceSettings.newHttpJsonBuilder().build();
    try (SqlDatabasesServiceClient client = SqlDatabasesServiceClient.create(settings)) {
      SqlDatabasesGetRequest request =
          SqlDatabasesGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setDatabase(databaseId)
              .build();

      Database response = client.get(request);
      System.out.println("Database Name: " + response.getName());
      System.out.println("Charset: " + response.getCharset());
      System.out.println("Collation: " + response.getCollation());
    }
  }
}
// [END sqladmin_v1beta4_sqldatabasesservice_get]