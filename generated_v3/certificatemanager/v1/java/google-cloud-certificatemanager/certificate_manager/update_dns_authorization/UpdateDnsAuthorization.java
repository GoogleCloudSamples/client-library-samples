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

// [START certificatemanager_v1_certificatemanager_dnsauthorization_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.certificatemanager.v1.CertificateManagerClient;
import com.google.cloud.certificatemanager.v1.DnsAuthorization;
import com.google.cloud.certificatemanager.v1.DnsAuthorizationName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateDnsAuthorization {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dnsAuthorizationId = "example-dns_authorization_id";
    updateDnsAuthorization(projectId, locationId, dnsAuthorizationId);
  }

  public static void updateDnsAuthorization(
      String projectId, String locationId, String dnsAuthorizationId) throws Exception {
    try (CertificateManagerClient client = CertificateManagerClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      DnsAuthorization dnsAuthorization =
          DnsAuthorization.newBuilder()
              .setName(
                  DnsAuthorizationName.of(projectId, locationId, dnsAuthorizationId).toString())
              .setDescription("Updated description for DNS authorization")
              .build();

      DnsAuthorization response =
          client.updateDnsAuthorizationAsync(dnsAuthorization, updateMask).get();
      System.out.println("Updated DNS authorization: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateDnsAuthorization request failed for DNS authorization "
              + dnsAuthorizationId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateDnsAuthorization operation failed for DNS authorization "
              + dnsAuthorizationId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: UpdateDnsAuthorization operation interrupted for DNS authorization "
              + dnsAuthorizationId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END certificatemanager_v1_certificatemanager_dnsauthorization_update]