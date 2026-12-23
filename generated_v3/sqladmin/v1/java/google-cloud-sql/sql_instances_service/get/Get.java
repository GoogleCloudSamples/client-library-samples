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

package com.google.cloud.sql.v1;

// [START sqladmin_v1_sqlinstancesservice_get]
import com.google.cloud.sql.v1.DatabaseInstance;
import com.google.cloud.sql.v1.SqlInstancesGetRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import java.io.IOException;

public class Get {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    get(projectId, instanceId);
  }

  /** Retrieves a Cloud SQL instance resource. */
  public static void get(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesGetRequest request =
          SqlInstancesGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      DatabaseInstance response = client.get(request);
      System.out.printf("Instance Name: %s%n", response.getName());
      System.out.printf("Database Version: %s%n", response.getDatabaseVersion());
      System.out.printf("Region: %s%n", response.getRegion());
      System.out.printf("State: %s%n", response.getState());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_get]