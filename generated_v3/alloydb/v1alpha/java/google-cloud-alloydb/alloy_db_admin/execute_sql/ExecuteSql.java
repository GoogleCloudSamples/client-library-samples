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

package com.google.cloud.alloydb.v1alpha;

// [START alloydb_v1alpha_alloydbadmin_execute_sql]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.ExecuteSqlRequest;
import com.google.cloud.alloydb.v1alpha.ExecuteSqlResponse;
import com.google.cloud.alloydb.v1alpha.InstanceName;
import com.google.cloud.alloydb.v1alpha.SqlResult;

public class ExecuteSql {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String instanceId = "example-instance-id";
    String password = "example-password";
    executeSql(projectId, locationId, clusterId, instanceId, password);
  }

  public static void executeSql(
      String projectId, String locationId, String clusterId, String instanceId, String password)
      throws Exception {
    // Initialize client that will be closed when the block finishes.
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String instance = InstanceName.of(projectId, locationId, clusterId, instanceId).toString();
      String sqlStatement = "SELECT 1;";
      String user = "postgres";
      String database = "postgres";

      ExecuteSqlRequest request =
          ExecuteSqlRequest.newBuilder()
              .setInstance(instance)
              .setDatabase(database)
              .setUser(user)
              .setPassword(password)
              .setSqlStatement(sqlStatement)
              .build();

      ExecuteSqlResponse response = client.executeSql(request);
      System.out.printf("SQL statement executed successfully: %s%n", sqlStatement);
      for (SqlResult sqlResult : response.getSqlResultsList()) {
        System.out.printf(
            "Result set returned %d column(s) and %d row(s)%n",
            sqlResult.getColumnsCount(), sqlResult.getRowsCount());
      }
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_execute_sql]