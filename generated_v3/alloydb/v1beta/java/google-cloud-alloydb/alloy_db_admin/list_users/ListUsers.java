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

// [START alloydb_v1beta_alloydbadmin_users_list]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.User;

public class ListUsers {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    listUsers(projectId, locationId, clusterId);
  }

  public static void listUsers(String projectId, String locationId, String clusterId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      for (User user : client.listUsers(parent).iterateAll()) {
        System.out.println("User name: " + user.getName());
        System.out.println("User type: " + user.getUserType());
        System.out.println("Database roles: " + user.getDatabaseRolesList());
      }
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_users_list]