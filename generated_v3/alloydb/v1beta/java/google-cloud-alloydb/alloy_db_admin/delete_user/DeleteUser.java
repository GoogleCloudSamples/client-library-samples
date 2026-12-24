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

// [START alloydb_v1beta_alloydbadmin_user_delete]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.UserName;

public class DeleteUser {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String userId = "example-user_id";
    deleteUser(projectId, locationId, clusterId, userId);
  }

  public static void deleteUser(String projectId, String locationId, String clusterId, String userId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = UserName.of(projectId, locationId, clusterId, userId).toString();
      client.deleteUser(name);
      System.out.println("Deleted user: " + name);
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_user_delete]