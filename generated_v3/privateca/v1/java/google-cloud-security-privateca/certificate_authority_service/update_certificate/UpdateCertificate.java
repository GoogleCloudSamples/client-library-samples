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

// [START privateca_v1_certificateauthorityservice_certificate_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.security.privateca.v1.Certificate;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import com.google.cloud.security.privateca.v1.CertificateName;
import com.google.protobuf.FieldMask;

public class UpdateCertificate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String caPoolId = "example-ca_pool_id";
    String certificateId = "example-certificate_id";
    updateCertificate(projectId, locationId, caPoolId, certificateId);
  }

  public static void updateCertificate(
      String projectId, String locationId, String caPoolId, String certificateId)
      throws Exception {
    // Initialize the client that will be used to send requests.
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      // Build the certificate with updated label attributes.
      Certificate certificate =
          Certificate.newBuilder()
              .setName(
                  CertificateName.of(projectId, locationId, caPoolId, certificateId).toString())
              .putLabels("env", "test")
              .build();

      // Define the field mask to indicate only labels should be updated.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      Certificate response = client.updateCertificate(certificate, updateMask);
      System.out.println("Updated certificate: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateCertificate request failed for certificate "
              + certificateId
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
// [END privateca_v1_certificateauthorityservice_certificate_update]