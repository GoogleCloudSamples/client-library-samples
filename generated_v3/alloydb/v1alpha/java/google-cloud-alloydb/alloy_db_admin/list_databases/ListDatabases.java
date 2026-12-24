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

// [START alloydb_v1alpha_alloydbadmin_databases_list]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.Database;
import java.io.IOException;

public class ListDatabases {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    listDatabases(projectId, locationId, clusterId);
  }

  public static void listDatabases(String projectId, String locationId, String clusterId)
      throws Exception {
    // Initialize client using HTTP/JSON transport to avoid gRPC header size limits.
    AlloyDBAdminSettings settings = AlloyDBAdminSettings.newHttpJsonBuilder().build();
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settings)) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();

      // Iterate through each database in the specified cluster and print details.
      for (Database database : client.listDatabases(parent).iterateAll()) {
        System.out.println("Database: " + database.getName());
      }
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_databases_list]