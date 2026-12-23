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

package com.google.cloud.sqladmin.v1;

// [START sqladmin_v1_sqlinstancesservice_patch]
import com.google.cloud.sql.v1.DatabaseInstance;
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.Settings;
import com.google.cloud.sql.v1.SqlInstancesPatchRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import java.io.IOException;

public class Patch {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    patch(projectId, instanceId);
  }

  /** Patches a Cloud SQL instance by updating its user labels. */
  public static void patch(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings clientSettings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(clientSettings)) {
      // Configure instance settings to update user labels.
      Settings settings = Settings.newBuilder().putUserLabels("env", "test").build();

      DatabaseInstance body = DatabaseInstance.newBuilder().setSettings(settings).build();

      SqlInstancesPatchRequest request =
          SqlInstancesPatchRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      // Initiate the patch operation.
      Operation operation = client.patch(request);

      System.out.println("Operation Name: " + operation.getName());
      System.out.println("Operation Status: " + operation.getStatus());
      System.out.println("Target Instance ID: " + operation.getTargetId());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_patch]