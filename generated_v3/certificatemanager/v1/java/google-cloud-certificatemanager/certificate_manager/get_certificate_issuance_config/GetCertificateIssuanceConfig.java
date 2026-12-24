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

// [START certificatemanager_v1_certificatemanager_certificateissuanceconfig_get]
import com.google.cloud.certificatemanager.v1.CertificateIssuanceConfig;
import com.google.cloud.certificatemanager.v1.CertificateIssuanceConfigName;
import com.google.cloud.certificatemanager.v1.CertificateManagerClient;

public class GetCertificateIssuanceConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String certificateIssuanceConfigId = "example-certificate-issuance-config-id";
    getCertificateIssuanceConfig(projectId, locationId, certificateIssuanceConfigId);
  }

  public static void getCertificateIssuanceConfig(
      String projectId, String locationId, String certificateIssuanceConfigId) throws Exception {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (CertificateManagerClient client = CertificateManagerClient.create()) {
      String name =
          CertificateIssuanceConfigName.of(projectId, locationId, certificateIssuanceConfigId)
              .toString();

      CertificateIssuanceConfig certificateIssuanceConfig =
          client.getCertificateIssuanceConfig(name);

      System.out.println(
          "Retrieved Certificate Issuance Config: " + certificateIssuanceConfig.getName());
    }
  }
}
// [END certificatemanager_v1_certificatemanager_certificateissuanceconfig_get]