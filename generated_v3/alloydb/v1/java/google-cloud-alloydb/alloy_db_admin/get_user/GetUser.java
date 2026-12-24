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

package com.google.cloud.alloydb.v1;

// [START alloydb_v1_alloydbadmin_user_get]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.User;
import com.google.cloud.alloydb.v1.UserName;

public class GetUser {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String clusterId = "example-cluster-id";
    String userId = "postgres";
    getUser(projectId, locationId, clusterId, userId);
  }

  /** Retrieves details of a database user in an AlloyDB cluster. */
  public static void getUser(String projectId, String locationId, String clusterId, String userId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = UserName.of(projectId, locationId, clusterId, userId).toString();

      User user = client.getUser(name);
      System.out.println("Retrieved user: " + user.getName());
      System.out.println("User type: " + user.getUserType());
    }
  }
}
// [END alloydb_v1_alloydbadmin_user_get]