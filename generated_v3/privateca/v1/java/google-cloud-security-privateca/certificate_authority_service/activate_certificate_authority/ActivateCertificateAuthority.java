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

// [START privateca_v1_certificateauthorityservice_activate_certificate_authority]
import com.google.cloud.security.privateca.v1.ActivateCertificateAuthorityRequest;
import com.google.cloud.security.privateca.v1.CaPoolName;
import com.google.cloud.security.privateca.v1.Certificate;
import com.google.cloud.security.privateca.v1.CertificateAuthority;
import com.google.cloud.security.privateca.v1.CertificateAuthorityName;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import com.google.cloud.security.privateca.v1.CreateCertificateRequest;
import com.google.cloud.security.privateca.v1.SubordinateConfig;
import com.google.protobuf.Duration;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ActivateCertificateAuthority {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String caPoolId = "example-ca-pool-id";
    String certificateAuthorityId = "example-certificate-authority-id";
    activateCertificateAuthority(projectId, locationId, caPoolId, certificateAuthorityId);
  }

  /**
   * Activates a subordinate Certificate Authority that is awaiting user activation.
   */
  public static void activateCertificateAuthority(
      String projectId, String locationId, String caPoolId, String certificateAuthorityId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      String name =
          CertificateAuthorityName.of(projectId, locationId, caPoolId, certificateAuthorityId)
              .toString();

      String pemCsr = client.fetchCertificateAuthorityCsr(name).getPemCsr();
      Certificate issuedCertificate =
          client.createCertificate(
              CreateCertificateRequest.newBuilder()
                  .setParent(CaPoolName.of(projectId, locationId, caPoolId).toString())
                  .setCertificateId("subordinate-ca-cert-" + System.currentTimeMillis())
                  .setCertificate(
                      Certificate.newBuilder()
                          .setPemCsr(pemCsr)
                          .setLifetime(Duration.newBuilder().setSeconds(31536000L).build())
                          .build())
                  .build());

      String pemCaCertificate = issuedCertificate.getPemCertificate();

      SubordinateConfig subordinateConfig =
          SubordinateConfig.newBuilder()
              .setPemIssuerChain(
                  SubordinateConfig.SubordinateConfigChain.newBuilder()
                      .addAllPemCertificates(issuedCertificate.getPemCertificateChainList())
                      .build())
              .build();

      ActivateCertificateAuthorityRequest request =
          ActivateCertificateAuthorityRequest.newBuilder()
              .setName(name)
              .setPemCaCertificate(pemCaCertificate)
              .setSubordinateConfig(subordinateConfig)
              .build();

      CertificateAuthority response =
          client.activateCertificateAuthorityAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Certificate Authority activated: " + response.getName());
      System.out.println("Certificate Authority state: " + response.getState());
    }
  }
}
// [END privateca_v1_certificateauthorityservice_activate_certificate_authority]