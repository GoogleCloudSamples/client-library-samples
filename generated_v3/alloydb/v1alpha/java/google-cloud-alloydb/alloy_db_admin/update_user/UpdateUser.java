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

// [START alloydb_v1alpha_alloydbadmin_user_update]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.User;
import com.google.cloud.alloydb.v1alpha.UserName;
import com.google.protobuf.FieldMask;

public class UpdateUser {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String userId = "example-user_id";
    updateUser(projectId, locationId, clusterId, userId);
  }

  public static void updateUser(
      String projectId, String locationId, String clusterId, String userId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      User user =
          User.newBuilder()
              .setName(UserName.of(projectId, locationId, clusterId, userId).toString())
              .addDatabaseRoles("alloydbsuperuser")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("database_roles").build();

      User response = client.updateUser(user, updateMask);
      System.out.printf("Updated user: %s%n", response.getName());
      System.out.printf("Assigned database roles: %s%n", response.getDatabaseRolesList());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_user_update]