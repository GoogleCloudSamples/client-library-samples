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

// [START privateca_v1_certificateauthorityservice_certificateauthority_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.security.privateca.v1.CaPoolName;
import com.google.cloud.security.privateca.v1.CertificateAuthority;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import com.google.cloud.security.privateca.v1.CertificateConfig;
import com.google.cloud.security.privateca.v1.CertificateConfig.SubjectConfig;
import com.google.cloud.security.privateca.v1.KeyUsage;
import com.google.cloud.security.privateca.v1.Subject;
import com.google.cloud.security.privateca.v1.X509Parameters;
import com.google.cloud.security.privateca.v1.X509Parameters.CaOptions;
import com.google.protobuf.Duration;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateCertificateAuthority {

  public static void main(String[] args) {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String caPoolId = "example-ca_pool_id";
    String certificateAuthorityId = "example-certificate_authority_id";
    createCertificateAuthority(projectId, locationId, caPoolId, certificateAuthorityId);
  }

  public static void createCertificateAuthority(
      String projectId, String locationId, String caPoolId, String certificateAuthorityId) {
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      String parent = CaPoolName.of(projectId, locationId, caPoolId).toString();

      Subject subject =
          Subject.newBuilder()
              .setCommonName("Sample Root CA")
              .setOrganization("Sample Org")
              .build();

      SubjectConfig subjectConfig = SubjectConfig.newBuilder().setSubject(subject).build();

      CaOptions caOptions =
          CaOptions.newBuilder().setIsCa(true).setMaxIssuerPathLength(1).build();

      KeyUsage.KeyUsageOptions baseKeyUsage =
          KeyUsage.KeyUsageOptions.newBuilder().setCertSign(true).setCrlSign(true).build();

      KeyUsage keyUsage = KeyUsage.newBuilder().setBaseKeyUsage(baseKeyUsage).build();

      X509Parameters x509Config =
          X509Parameters.newBuilder().setCaOptions(caOptions).setKeyUsage(keyUsage).build();

      CertificateConfig config =
          CertificateConfig.newBuilder()
              .setSubjectConfig(subjectConfig)
              .setX509Config(x509Config)
              .build();

      CertificateAuthority.KeyVersionSpec keySpec =
          CertificateAuthority.KeyVersionSpec.newBuilder()
              .setAlgorithm(CertificateAuthority.SignHashAlgorithm.RSA_PSS_2048_SHA256)
              .build();

      // Configure a self-signed root certificate authority valid for 10 years (315,360,000 seconds)
      CertificateAuthority certificateAuthority =
          CertificateAuthority.newBuilder()
              .setType(CertificateAuthority.Type.SELF_SIGNED)
              .setLifetime(Duration.newBuilder().setSeconds(315360000L).build())
              .setKeySpec(keySpec)
              .setConfig(config)
              .build();

      CertificateAuthority response =
          client
              .createCertificateAuthorityAsync(parent, certificateAuthority, certificateAuthorityId)
              .get();

      System.out.println("Certificate Authority created: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the certificate authority ID is unique within the CA pool and location: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateCertificateAuthority request failed for certificate authority %s in"
                  + " pool %s, project %s, location %s: %s",
              certificateAuthorityId, caPoolId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: CreateCertificateAuthority long-running operation failed for certificate"
                  + " authority %s in pool %s, project %s, location %s: %s",
              certificateAuthorityId, caPoolId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: CreateCertificateAuthority operation interrupted for certificate authority"
                  + " %s in pool %s, project %s, location %s: %s",
              certificateAuthorityId, caPoolId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize CertificateAuthorityServiceClient for project %s,"
                  + " location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END privateca_v1_certificateauthorityservice_certificateauthority_create]