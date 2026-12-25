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

// [START certificatemanager_v1_certificatemanager_dnsauthorization_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.certificatemanager.v1.CertificateManagerClient;
import com.google.cloud.certificatemanager.v1.DnsAuthorization;

public class GetDnsAuthorization {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dnsAuthorizationId = "example-dns_authorization_id";
    getDnsAuthorization(projectId, locationId, dnsAuthorizationId);
  }

  public static void getDnsAuthorization(
      String projectId, String locationId, String dnsAuthorizationId) throws Exception {
    try (CertificateManagerClient client = CertificateManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dnsAuthorizations/%s",
              projectId, locationId, dnsAuthorizationId);

      DnsAuthorization dnsAuthorization = client.getDnsAuthorization(name);

      System.out.println("DNS Authorization Name: " + dnsAuthorization.getName());
      System.out.println("Domain: " + dnsAuthorization.getDomain());
      if (dnsAuthorization.hasDnsResourceRecord()) {
        System.out.println(
            "DNS Record Name: " + dnsAuthorization.getDnsResourceRecord().getName());
        System.out.println(
            "DNS Record Type: " + dnsAuthorization.getDnsResourceRecord().getType());
        System.out.println(
            "DNS Record Data: " + dnsAuthorization.getDnsResourceRecord().getData());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetDnsAuthorization request failed for DNS authorization "
              + dnsAuthorizationId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END certificatemanager_v1_certificatemanager_dnsauthorization_get]