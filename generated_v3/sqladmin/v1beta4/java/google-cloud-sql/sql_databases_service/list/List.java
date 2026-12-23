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

package com.google.cloud.sqladmin.v1beta4;

// [START sqladmin_v1beta4_sqldatabasesservice_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.sql.v1beta4.Database;
import com.google.cloud.sql.v1beta4.DatabasesListResponse;
import com.google.cloud.sql.v1beta4.SqlDatabasesListRequest;
import com.google.cloud.sql.v1beta4.SqlDatabasesServiceClient;
import com.google.cloud.sql.v1beta4.SqlDatabasesServiceSettings;
import java.io.IOException;

public class List {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    list(projectId, instanceId);
  }

  /** Lists databases in a Cloud SQL instance. */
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
        System.out.println("Database name: " + database.getName());
        System.out.println("  Charset: " + database.getCharset());
        System.out.println("  Collation: " + database.getCollation());
        System.out.println("  Instance: " + database.getInstance());
      }
    } catch (ApiException e) {
      System.err.println(
          "error: failed to list databases for project="
              + projectId
              + " instance="
              + instanceId
              + ": "
              + e.getMessage());
      throw e;
    }
  }
}
// [END sqladmin_v1beta4_sqldatabasesservice_list]
