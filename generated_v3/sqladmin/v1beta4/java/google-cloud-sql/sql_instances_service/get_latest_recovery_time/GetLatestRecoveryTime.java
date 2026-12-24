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

// [START sqladmin_v1beta4_sqlinstancesservice_latestrecoverytime_get]
import com.google.cloud.sql.v1beta4.SqlInstancesGetLatestRecoveryTimeRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesGetLatestRecoveryTimeResponse;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import java.io.IOException;
import java.time.Instant;

public class GetLatestRecoveryTime {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    getLatestRecoveryTime(projectId, instanceId);
  }

  // Retrieves the point-in-time recovery timestamp for a Cloud SQL instance.
  public static void getLatestRecoveryTime(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesGetLatestRecoveryTimeRequest request =
          SqlInstancesGetLatestRecoveryTimeRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      SqlInstancesGetLatestRecoveryTimeResponse response = client.getLatestRecoveryTime(request);

      if (response.hasLatestRecoveryTime()) {
        Instant recoveryTime =
            Instant.ofEpochSecond(
                response.getLatestRecoveryTime().getSeconds(),
                response.getLatestRecoveryTime().getNanos());
        System.out.println("Latest recovery time: " + recoveryTime);
      } else {
        System.out.println("No recovery time available for instance: " + instanceId);
      }
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_latestrecoverytime_get]