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

package com.google.cloud.alloydb.v1beta;

// [START alloydb_v1beta_alloydbadmin_execute_sql]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.ExecuteSqlRequest;
import com.google.cloud.alloydb.v1beta.ExecuteSqlResponse;
import com.google.cloud.alloydb.v1beta.InstanceName;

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
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String database = "postgres";
      String user = "postgres";
      String sqlStatement = "SELECT 1;";
      String instance = InstanceName.of(projectId, locationId, clusterId, instanceId).toString();

      ExecuteSqlRequest request =
          ExecuteSqlRequest.newBuilder()
              .setInstance(instance)
              .setDatabase(database)
              .setUser(user)
              .setPassword(password)
              .setSqlStatement(sqlStatement)
              .build();

      ExecuteSqlResponse response = client.executeSql(request);
      System.out.println("SQL execution completed with " + response.getSqlResultsCount() + " result set(s).");
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_execute_sql]