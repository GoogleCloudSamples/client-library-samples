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

// [START alloydb_v1alpha_alloydbadmin_user_get]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1alpha.User;
import com.google.cloud.alloydb.v1alpha.UserName;

public class GetUser {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String userId = "example-user-id";
    getUser(projectId, locationId, clusterId, userId);
  }

  public static void getUser(String projectId, String locationId, String clusterId, String userId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (AlloyDBAdminClient client =
        AlloyDBAdminClient.create(AlloyDBAdminSettings.newHttpJsonBuilder().build())) {
      String name = UserName.of(projectId, locationId, clusterId, userId).toString();
      User user = client.getUser(name);
      System.out.println("User name: " + user.getName());
      System.out.println("User type: " + user.getUserType());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_user_get]