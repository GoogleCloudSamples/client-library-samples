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

// [START privateca_v1_certificateauthorityservice_enable_certificate_authority]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.security.privateca.v1.CertificateAuthority;
import com.google.cloud.security.privateca.v1.CertificateAuthorityName;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class EnableCertificateAuthority {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String caPoolId = "example-ca_pool_id";
    String certificateAuthorityId = "example-certificate_authority_id";
    enableCertificateAuthority(projectId, locationId, caPoolId, certificateAuthorityId);
  }

  public static void enableCertificateAuthority(
      String projectId, String locationId, String caPoolId, String certificateAuthorityId)
      throws Exception {
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      String name =
          CertificateAuthorityName.of(projectId, locationId, caPoolId, certificateAuthorityId)
              .toString();

      // EnableCertificateAuthority returns a long-running operation.
      CertificateAuthority certificateAuthority =
          client.enableCertificateAuthorityAsync(name).get(5, TimeUnit.MINUTES);

      System.out.println(
          "Certificate Authority enabled successfully: " + certificateAuthority.getName());
      System.out.println("State: " + certificateAuthority.getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the Certificate Authority exists and the identifiers are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: EnableCertificateAuthority request failed for Certificate Authority %s in CA"
                  + " pool %s, location %s, project %s: %s",
              certificateAuthorityId, caPoolId, locationId, projectId, e.getMessage()));
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          String.format(
              "Error: EnableCertificateAuthority operation was interrupted for Certificate"
                  + " Authority %s in CA pool %s, location %s, project %s: %s",
              certificateAuthorityId, caPoolId, locationId, projectId, e.getMessage()));
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: EnableCertificateAuthority operation failed during execution for Certificate"
                  + " Authority %s in CA pool %s, location %s, project %s: %s",
              certificateAuthorityId, caPoolId, locationId, projectId, e.getMessage()));
    } catch (TimeoutException e) {
      System.err.println(
          String.format(
              "Error: EnableCertificateAuthority operation timed out for Certificate Authority %s in"
                  + " CA pool %s, location %s, project %s: %s",
              certificateAuthorityId, caPoolId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create CertificateAuthorityServiceClient: %s", e.getMessage()));
    }
  }
}
// [END privateca_v1_certificateauthorityservice_enable_certificate_authority]