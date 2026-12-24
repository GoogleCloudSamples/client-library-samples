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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_networksecurity_servertlspolicy_get]
import com.google.cloud.networksecurity.v1.GetServerTlsPolicyRequest;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.cloud.networksecurity.v1.ServerTlsPolicy;

public class GetServerTlsPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String serverTlsPolicyId = "example-server_tls_policy_id";
    getServerTlsPolicy(projectId, locationId, serverTlsPolicyId);
  }

  public static void getServerTlsPolicy(
      String projectId, String locationId, String serverTlsPolicyId) throws Exception {
    // Initialize client that will be closed when the try block completes.
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/serverTlsPolicies/%s",
              projectId, locationId, serverTlsPolicyId);

      GetServerTlsPolicyRequest request =
          GetServerTlsPolicyRequest.newBuilder().setName(name).build();

      ServerTlsPolicy response = client.getServerTlsPolicy(request);
      System.out.println("Server TLS Policy: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END networksecurity_v1_networksecurity_servertlspolicy_get]