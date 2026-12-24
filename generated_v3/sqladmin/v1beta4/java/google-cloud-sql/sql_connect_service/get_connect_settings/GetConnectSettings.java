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

// [START sqladmin_v1beta4_sqlconnectservice_connectsettings_get]
import com.google.cloud.sql.v1beta4.ConnectSettings;
import com.google.cloud.sql.v1beta4.GetConnectSettingsRequest;
import com.google.cloud.sql.v1beta4.SqlConnectServiceClient;
import com.google.cloud.sql.v1beta4.SqlConnectServiceSettings;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;

public class GetConnectSettings {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    getConnectSettings(projectId, instanceId);
  }

  // Retrieves connection settings for a Cloud SQL instance.
  public static void getConnectSettings(String projectId, String instanceId) throws IOException {
    // Initialize the client with Application Default Credentials (ADC) using HTTP/JSON transport.
    SqlConnectServiceSettings settings = SqlConnectServiceSettings.newHttpJsonBuilder().build();
    try (SqlConnectServiceClient client = SqlConnectServiceClient.create(settings)) {
      GetConnectSettingsRequest request =
          GetConnectSettingsRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setReadTime(
                  Timestamp.newBuilder()
                      .setSeconds(Instant.now().minusSeconds(5).getEpochSecond())
                      .build())
              .build();

      ConnectSettings response = client.getConnectSettings(request);
      System.out.println("Database version: " + response.getDatabaseVersion());
      System.out.println("Backend type: " + response.getBackendType());
      System.out.println("Region: " + response.getRegion());
    }
  }
}
// [END sqladmin_v1beta4_sqlconnectservice_connectsettings_get]