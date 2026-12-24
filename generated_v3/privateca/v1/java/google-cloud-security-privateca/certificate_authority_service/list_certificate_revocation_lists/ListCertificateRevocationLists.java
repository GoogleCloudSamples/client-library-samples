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

package com.google.cloud.security.privateca.v1;

// [START privateca_v1_certificateauthorityservice_certificaterevocationlists_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.security.privateca.v1.CertificateAuthorityName;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import com.google.cloud.security.privateca.v1.CertificateRevocationList;
import java.io.IOException;

public class ListCertificateRevocationLists {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String caPoolId = "example-ca-pool-id";
    String certificateAuthorityId = "example-ca-id";
    listCertificateRevocationLists(projectId, locationId, caPoolId, certificateAuthorityId);
  }

  public static void listCertificateRevocationLists(
      String projectId, String locationId, String caPoolId, String certificateAuthorityId)
      throws IOException {
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      String parent =
          CertificateAuthorityName.of(projectId, locationId, caPoolId, certificateAuthorityId)
              .toString();

      for (CertificateRevocationList crl :
          client.listCertificateRevocationLists(parent).iterateAll()) {
        System.out.println("Certificate Revocation List: " + crl.getName());
        System.out.println("State: " + crl.getState());
        System.out.println("Sequence Number: " + crl.getSequenceNumber());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListCertificateRevocationLists request failed for certificate authority "
              + certificateAuthorityId
              + " in CA pool "
              + caPoolId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END privateca_v1_certificateauthorityservice_certificaterevocationlists_list]