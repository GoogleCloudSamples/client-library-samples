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

// [START alloydb_v1beta_alloydbadmin_database_create]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.Database;

public class CreateDatabase {

  public static void main(String[] args) throws Exception {
    String databaseId = "example_database_id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    createDatabase(databaseId, projectId, locationId, clusterId);
  }

  public static void createDatabase(
      String databaseId, String projectId, String locationId, String clusterId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      Database database = Database.newBuilder().setCharset("UTF8").build();
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();

      Database response = client.createDatabase(parent, database, databaseId);
      System.out.println("Created database: " + response.getName());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_database_create]