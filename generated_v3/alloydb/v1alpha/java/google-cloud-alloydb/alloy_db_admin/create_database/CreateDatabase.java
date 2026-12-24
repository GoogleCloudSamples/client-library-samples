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

// [START alloydb_v1alpha_alloydbadmin_database_create]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.Database;
import java.io.IOException;

public class CreateDatabase {

  public static void main(String[] args) throws Exception {
    String databaseId = "example-database_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    createDatabase(databaseId, projectId, locationId, clusterId);
  }

  public static void createDatabase(
      String databaseId, String projectId, String locationId, String clusterId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      Database database = Database.newBuilder().setCharset("UTF8").build();

      Database response = client.createDatabase(parent, database, databaseId);
      System.out.println("Created database: " + response.getName());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_database_create]