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

// [START alloydb_v1beta_alloydbadmin_databases_list]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.Database;
import java.io.IOException;

public class ListDatabases {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    listDatabases(projectId, locationId, clusterId);
  }

  public static void listDatabases(String projectId, String locationId, String clusterId)
      throws Exception {
    AlloyDBAdminSettings settings = AlloyDBAdminSettings.newHttpJsonBuilder().build();
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settings)) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      int count = 0;
      for (Database database : client.listDatabases(parent).iterateAll()) {
        System.out.println("Database: " + database.getName());
        count++;
      }
      System.out.println("Total databases: " + count);
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_databases_list]