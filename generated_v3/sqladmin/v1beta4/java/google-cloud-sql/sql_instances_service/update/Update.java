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

// [START sqladmin_v1beta4_sqlinstancesservice_update]
import com.google.cloud.sql.v1beta4.DatabaseInstance;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.Settings;
import com.google.cloud.sql.v1beta4.SqlInstancesGetRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SqlInstancesUpdateRequest;
import java.io.IOException;

public class Update {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    update(projectId, instanceId);
  }

  /** Updates user labels on an existing Cloud SQL instance. */
  public static void update(String projectId, String instanceId) throws IOException {
    try (SqlInstancesServiceClient client =
        SqlInstancesServiceClient.create(
            SqlInstancesServiceSettings.newHttpJsonBuilder().build())) {
      // Retrieve the existing instance to maintain settings version and prevent concurrent conflicts
      SqlInstancesGetRequest getRequest =
          SqlInstancesGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();
      DatabaseInstance currentInstance = client.get(getRequest);

      // Preserve existing configuration and update user labels
      Settings updatedSettings =
          currentInstance.getSettings().toBuilder()
              .putUserLabels("env", "staging")
              .build();

      DatabaseInstance body =
          currentInstance.toBuilder()
              .setSettings(updatedSettings)
              .build();

      SqlInstancesUpdateRequest updateRequest =
          SqlInstancesUpdateRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation operation = client.update(updateRequest);
      System.out.println("Operation name: " + operation.getName());
      System.out.println("Operation status: " + operation.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_update]