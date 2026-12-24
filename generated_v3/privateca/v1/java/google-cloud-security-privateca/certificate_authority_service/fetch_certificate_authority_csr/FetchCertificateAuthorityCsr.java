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

// [START privateca_v1_certificateauthorityservice_fetch_certificate_authority_csr]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.security.privateca.v1.CertificateAuthorityName;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import com.google.cloud.security.privateca.v1.FetchCertificateAuthorityCsrResponse;
import java.io.IOException;

public class FetchCertificateAuthorityCsr {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String caPoolId = "example-ca-pool-id";
    String certificateAuthorityId = "example-subordinate-ca-id";
    fetchCertificateAuthorityCsr(projectId, locationId, caPoolId, certificateAuthorityId);
  }

  public static void fetchCertificateAuthorityCsr(
      String projectId, String locationId, String caPoolId, String certificateAuthorityId)
      throws Exception {
    // Construct the resource name for the subordinate Certificate Authority.
    String name =
        CertificateAuthorityName.of(projectId, locationId, caPoolId, certificateAuthorityId)
            .toString();

    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      FetchCertificateAuthorityCsrResponse response = client.fetchCertificateAuthorityCsr(name);
      System.out.println("Fetched CSR for Certificate Authority: " + name);
      System.out.println(response.getPemCsr());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the Certificate Authority exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: FetchCertificateAuthorityCsr request failed for Certificate Authority %s in CA Pool %s in location %s and project %s: %s",
              certificateAuthorityId, caPoolId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CertificateAuthorityServiceClient: " + e.getMessage());
    }
  }
}
// [END privateca_v1_certificateauthorityservice_fetch_certificate_authority_csr]