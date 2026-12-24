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

package com.google.cloud.certificatemanager.v1;

// [START certificatemanager_v1_certificatemanager_trustconfig_get]
import com.google.cloud.certificatemanager.v1.CertificateManagerClient;
import com.google.cloud.certificatemanager.v1.TrustConfig;

public class GetTrustConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String trustConfigId = "example-trust_config_id";
    getTrustConfig(projectId, locationId, trustConfigId);
  }

  public static void getTrustConfig(String projectId, String locationId, String trustConfigId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CertificateManagerClient client = CertificateManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/trustConfigs/%s", projectId, locationId, trustConfigId);

      TrustConfig response = client.getTrustConfig(name);

      System.out.println("Trust config name: " + response.getName());
      System.out.println("Trust config description: " + response.getDescription());
      System.out.println("Trust config update time: " + response.getUpdateTime());
    }
  }
}
// [END certificatemanager_v1_certificatemanager_trustconfig_get]