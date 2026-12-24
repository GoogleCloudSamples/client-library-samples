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

// [START sqladmin_v1beta4_sqlusersservice_delete]
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlUsersDeleteRequest;
import com.google.cloud.sql.v1beta4.SqlUsersServiceClient;
import com.google.cloud.sql.v1beta4.SqlUsersServiceSettings;
import java.io.IOException;

public class Delete {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String userId = "example-user-id";
    String host = "example-host";
    delete(projectId, instanceId, userId, host);
  }

  // Deletes an existing database user from a Cloud SQL instance.
  public static void delete(String projectId, String instanceId, String userId, String host)
      throws IOException {
    SqlUsersServiceSettings settings = SqlUsersServiceSettings.newHttpJsonBuilder().build();
    try (SqlUsersServiceClient client = SqlUsersServiceClient.create(settings)) {
      SqlUsersDeleteRequest.Builder requestBuilder =
          SqlUsersDeleteRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setName(userId);
      if (host != null && !host.isEmpty()) {
        requestBuilder.setHost(host);
      }

      Operation operation = client.delete(requestBuilder.build());
      System.out.printf("Operation initiated: %s%n", operation.getName());
      System.out.printf("Operation status: %s%n", operation.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqlusersservice_delete]