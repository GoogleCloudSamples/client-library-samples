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

package com.google.cloud.networksecurity.v1beta1;

// [START networksecurity_v1beta1_networksecurity_clienttlspolicy_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networksecurity.v1beta1.ClientTlsPolicy;
import com.google.cloud.networksecurity.v1beta1.NetworkSecurityClient;
import java.io.IOException;

public class GetClientTlsPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clientTlsPolicyId = "example-client_tls_policy_id";
    getClientTlsPolicy(projectId, locationId, clientTlsPolicyId);
  }

  public static void getClientTlsPolicy(
      String projectId, String locationId, String clientTlsPolicyId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/clientTlsPolicies/%s",
              projectId, locationId, clientTlsPolicyId);

      ClientTlsPolicy response = client.getClientTlsPolicy(name);
      System.out.println("Client TLS policy retrieved: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetClientTlsPolicy request failed for client TLS policy %s in location %s"
                  + " and project %s: %s",
              clientTlsPolicyId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END networksecurity_v1beta1_networksecurity_clienttlspolicy_get]