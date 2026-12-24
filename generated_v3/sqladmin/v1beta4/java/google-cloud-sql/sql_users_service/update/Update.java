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

package com.google.cloud.sqladmin.v1beta4;

// [START sqladmin_v1beta4_sqlusersservice_update]
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlUsersGetRequest;
import com.google.cloud.sql.v1beta4.SqlUsersServiceClient;
import com.google.cloud.sql.v1beta4.SqlUsersServiceSettings;
import com.google.cloud.sql.v1beta4.SqlUsersUpdateRequest;
import com.google.cloud.sql.v1beta4.User;
import java.io.IOException;

public class Update {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String userId = "example-user-id";
    update(projectId, instanceId, userId);
  }

  /** Updates an existing database user on a Cloud SQL instance. */
  public static void update(String projectId, String instanceId, String userId)
      throws IOException {
    SqlUsersServiceSettings settings = SqlUsersServiceSettings.newHttpJsonBuilder().build();
    try (SqlUsersServiceClient client = SqlUsersServiceClient.create(settings)) {
      // Retrieve the existing user to preserve configuration during full resource replacement.
      SqlUsersGetRequest getRequest =
          SqlUsersGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setName(userId)
              .build();
      User existingUser = client.get(getRequest);

      // Modify the mutable field while retaining current user metadata.
      User user =
          existingUser.toBuilder()
              .clearDatabaseRoles()
              .clearServerRoles()
              .setPassword("example-updated-password")
              .build();

      SqlUsersUpdateRequest.Builder updateRequestBuilder =
          SqlUsersUpdateRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setName(userId)
              .setBody(user);
      if (!existingUser.getHost().isEmpty()) {
        updateRequestBuilder.setHost(existingUser.getHost());
      }

      Operation operation = client.update(updateRequestBuilder.build());
      System.out.println("Update operation name: " + operation.getName());
      System.out.println("Operation status: " + operation.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqlusersservice_update]