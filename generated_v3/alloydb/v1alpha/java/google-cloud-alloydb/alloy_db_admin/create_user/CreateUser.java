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

// [START alloydb_v1alpha_alloydbadmin_user_create]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.User;

public class CreateUser {

  public static void main(String[] args) throws Exception {
    String userId = "example-user_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    createUser(userId, projectId, locationId, clusterId);
  }

  public static void createUser(
      String userId, String projectId, String locationId, String clusterId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      User user =
          User.newBuilder()
              .setUserType(User.UserType.ALLOYDB_BUILT_IN)
              .setPassword("example-password")
              .addDatabaseRoles("alloydbsuperuser")
              .build();

      User response = client.createUser(parent, user, userId);
      System.out.println("Created user: " + response.getName());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_user_create]