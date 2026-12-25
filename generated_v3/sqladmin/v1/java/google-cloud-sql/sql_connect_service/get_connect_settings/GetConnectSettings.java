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

// [START sqladmin_v1_sqlconnectservice_connectsettings_get]
import com.google.cloud.sql.v1.ConnectSettings;
import com.google.cloud.sql.v1.GetConnectSettingsRequest;
import com.google.cloud.sql.v1.IpMapping;
import com.google.cloud.sql.v1.SqlConnectServiceClient;
import com.google.cloud.sql.v1.SqlConnectServiceSettings;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;

public class GetConnectSettings {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    getConnectSettings(projectId, instanceId);
  }

  // Retrieves connection settings for a Cloud SQL instance using SqlConnectService.
  public static void getConnectSettings(String projectId, String instanceId) throws IOException {
    // Initialize client with Application Default Credentials (ADC) and HTTP/JSON transport
    SqlConnectServiceSettings clientSettings =
        SqlConnectServiceSettings.newHttpJsonBuilder().build();
    try (SqlConnectServiceClient client = SqlConnectServiceClient.create(clientSettings)) {
      GetConnectSettingsRequest request =
          GetConnectSettingsRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setReadTime(
                  Timestamp.newBuilder()
                      .setSeconds(Instant.now().minusSeconds(1).getEpochSecond())
                      .build())
              .build();

      ConnectSettings settings = client.getConnectSettings(request);

      System.out.println("Database version: " + settings.getDatabaseVersion());
      System.out.println("Region: " + settings.getRegion());
      for (IpMapping ipMapping : settings.getIpAddressesList()) {
        System.out.printf(
            "IP address: %s, Type: %s%n", ipMapping.getIpAddress(), ipMapping.getType());
      }
    }
  }
}
// [END sqladmin_v1_sqlconnectservice_connectsettings_get]