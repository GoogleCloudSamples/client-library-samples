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

// [START alloydb_v1beta_alloydbadmin_user_update]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.User;
import com.google.cloud.alloydb.v1beta.UserName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateUser {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String userId = "example-user-id";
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
      System.out.println("Updated user: " + response.getName());
      System.out.println("Database roles: " + response.getDatabaseRolesList());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_user_update]