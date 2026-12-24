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

// [START sqladmin_v1_sqlconnectservice_resolve_connect_settings]
import com.google.cloud.sql.v1.ConnectSettings;
import com.google.cloud.sql.v1.ResolveConnectSettingsRequest;
import com.google.cloud.sql.v1.SqlConnectServiceClient;
import com.google.cloud.sql.v1.SqlConnectServiceSettings;
import java.io.IOException;

public class ResolveConnectSettings {

  public static void main(String[] args) throws IOException {
    String locationId = "us-central1";
    String dnsName = "example-dns-name";
    resolveConnectSettings(locationId, dnsName);
  }

  /** Resolves connect settings for a Cloud SQL instance using its DNS name. */
  public static void resolveConnectSettings(String locationId, String dnsName) throws IOException {
    SqlConnectServiceSettings settings = SqlConnectServiceSettings.newHttpJsonBuilder().build();
    try (SqlConnectServiceClient client = SqlConnectServiceClient.create(settings)) {
      ResolveConnectSettingsRequest request =
          ResolveConnectSettingsRequest.newBuilder()
              .setLocation(locationId)
              .setDnsName(dnsName)
              .build();

      ConnectSettings response = client.resolveConnectSettings(request);

      System.out.printf("Backend Type: %s%n", response.getBackendType());
      System.out.printf("Connection Name: %s%n", response.getConnectionName());
      System.out.printf("Database Version: %s%n", response.getDatabaseVersion());
      System.out.printf("DNS Name: %s%n", response.getDnsName());
      System.out.printf("PSC Enabled: %s%n", response.getPscEnabled());
      System.out.printf("Region: %s%n", response.getRegion());
    }
  }
}
// [END sqladmin_v1_sqlconnectservice_resolve_connect_settings]