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

package com.google.cloud.privateca.v1;

// [START privateca_v1_certificateauthorityservice_certificaterevocationlist_get]
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import com.google.cloud.security.privateca.v1.CertificateRevocationList;
import com.google.cloud.security.privateca.v1.CertificateRevocationListName;
import java.io.IOException;

public class GetCertificateRevocationList {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String caPoolId = "example-ca-pool-id";
    String certificateAuthorityId = "example-certificate-authority-id";
    String certificateRevocationListId = "example-certificate-revocation-list-id";
    getCertificateRevocationList(
        projectId, locationId, caPoolId, certificateAuthorityId, certificateRevocationListId);
  }

  public static void getCertificateRevocationList(
      String projectId,
      String locationId,
      String caPoolId,
      String certificateAuthorityId,
      String certificateRevocationListId)
      throws IOException {
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      String name =
          CertificateRevocationListName.of(
                  projectId,
                  locationId,
                  caPoolId,
                  certificateAuthorityId,
                  certificateRevocationListId)
              .toString();

      CertificateRevocationList response = client.getCertificateRevocationList(name);

      System.out.println("Certificate Revocation List: " + response.getName());
      System.out.println("State: " + response.getState());
      System.out.println("Sequence number: " + response.getSequenceNumber());
      System.out.println("Access URL: " + response.getAccessUrl());
    }
  }
}
// [END privateca_v1_certificateauthorityservice_certificaterevocationlist_get]