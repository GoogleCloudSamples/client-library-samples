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

// [START sqladmin_v1_sqldatabasesservice_list]
import com.google.cloud.sql.v1.Database;
import com.google.cloud.sql.v1.DatabasesListResponse;
import com.google.cloud.sql.v1.SqlDatabasesListRequest;
import com.google.cloud.sql.v1.SqlDatabasesServiceClient;
import com.google.cloud.sql.v1.SqlDatabasesServiceSettings;
import java.io.IOException;

public class List {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    list(projectId, instanceId);
  }

  // Retrieve databases associated with the specified Cloud SQL instance
  public static void list(String projectId, String instanceId) throws IOException {
    SqlDatabasesServiceSettings settings = SqlDatabasesServiceSettings.newHttpJsonBuilder().build();
    try (SqlDatabasesServiceClient client = SqlDatabasesServiceClient.create(settings)) {
      SqlDatabasesListRequest request =
          SqlDatabasesListRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      DatabasesListResponse response = client.list(request);
      for (Database database : response.getItemsList()) {
        System.out.println("Database: " + database.getName());
      }
    }
  }
}
// [END sqladmin_v1_sqldatabasesservice_list]