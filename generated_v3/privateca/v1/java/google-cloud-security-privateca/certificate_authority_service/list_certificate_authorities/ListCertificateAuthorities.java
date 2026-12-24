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

// [START privateca_v1_certificateauthorityservice_certificateauthorities_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.security.privateca.v1.CertificateAuthority;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;

public class ListCertificateAuthorities {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String caPoolId = "example-ca_pool_id";
    listCertificateAuthorities(projectId, locationId, caPoolId);
  }

  public static void listCertificateAuthorities(
      String projectId, String locationId, String caPoolId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      String parent = CaPoolName.of(projectId, locationId, caPoolId).toString();

      for (CertificateAuthority certificateAuthority :
          client.listCertificateAuthorities(parent).iterateAll()) {
        System.out.println("Certificate Authority: " + certificateAuthority.getName());
        System.out.println("State: " + certificateAuthority.getState());
        System.out.println("Type: " + certificateAuthority.getType());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListCertificateAuthorities request failed for CA pool "
              + caPoolId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END privateca_v1_certificateauthorityservice_certificateauthorities_list]