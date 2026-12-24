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

// [START networksecurity_v1_networksecurity_tlsinspectionpolicy_create]
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.cloud.networksecurity.v1.TlsInspectionPolicy;

public class CreateTlsInspectionPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String tlsInspectionPolicyId = "example-tls_inspection_policy_id";
    String caPoolId = "example-ca_pool_id";
    createTlsInspectionPolicy(projectId, locationId, tlsInspectionPolicyId, caPoolId);
  }

  public static void createTlsInspectionPolicy(
      String projectId, String locationId, String tlsInspectionPolicyId, String caPoolId)
      throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String caPool =
          String.format("projects/%s/locations/%s/caPools/%s", projectId, locationId, caPoolId);

      TlsInspectionPolicy tlsInspectionPolicy =
          TlsInspectionPolicy.newBuilder()
              .setCaPool(caPool)
              .build();

      // CreateTlsInspectionPolicy is a long-running operation; wait for it to complete
      TlsInspectionPolicy response =
          client
              .createTlsInspectionPolicyAsync(parent, tlsInspectionPolicy, tlsInspectionPolicyId)
              .get();

      System.out.println("Created TLS inspection policy: " + response.getName());
    }
  }
}
// [END networksecurity_v1_networksecurity_tlsinspectionpolicy_create]