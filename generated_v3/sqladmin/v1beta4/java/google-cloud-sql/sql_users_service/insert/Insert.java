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

package com.google.cloud.sql.v1beta4;

// [START sqladmin_v1beta4_sqlusersservice_insert]
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlUsersInsertRequest;
import com.google.cloud.sql.v1beta4.SqlUsersServiceClient;
import com.google.cloud.sql.v1beta4.SqlUsersServiceSettings;
import com.google.cloud.sql.v1beta4.User;
import java.io.IOException;

public class Insert {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    insert(projectId, instanceId);
  }

  /** Creates a user in a Cloud SQL instance. */
  public static void insert(String projectId, String instanceId) throws IOException {
    SqlUsersServiceSettings settings = SqlUsersServiceSettings.newHttpJsonBuilder().build();
    try (SqlUsersServiceClient client = SqlUsersServiceClient.create(settings)) {
      // Host '%' permits connections from any host, required for MySQL user access.
      User user =
          User.newBuilder()
              .setName("example-user")
              .setPassword("ExamplePassword123!")
              .setHost("%")
              .build();

      SqlUsersInsertRequest request =
          SqlUsersInsertRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(user)
              .build();

      Operation response = client.insert(request);
      System.out.println("Operation ID: " + response.getName());
      System.out.println("Insert Time: " + response.getInsertTime());
      System.out.println("Operation Type: " + response.getOperationType());
      System.out.println("Status: " + response.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqlusersservice_insert]