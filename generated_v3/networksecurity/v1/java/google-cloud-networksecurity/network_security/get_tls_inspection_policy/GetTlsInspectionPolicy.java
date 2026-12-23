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

// [START networksecurity_v1_networksecurity_tlsinspectionpolicy_get]
import com.google.cloud.networksecurity.v1.GetTlsInspectionPolicyRequest;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.cloud.networksecurity.v1.TlsInspectionPolicy;

public class GetTlsInspectionPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String tlsInspectionPolicyId = "example-tls_inspection_policy_id";
    getTlsInspectionPolicy(projectId, locationId, tlsInspectionPolicyId);
  }

  public static void getTlsInspectionPolicy(
      String projectId, String locationId, String tlsInspectionPolicyId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/tlsInspectionPolicies/%s",
              projectId, locationId, tlsInspectionPolicyId);
      GetTlsInspectionPolicyRequest request =
          GetTlsInspectionPolicyRequest.newBuilder().setName(name).build();

      TlsInspectionPolicy response = client.getTlsInspectionPolicy(request);
      System.out.println("Retrieved TLS inspection policy: " + response.getName());
    }
  }
}
// [END networksecurity_v1_networksecurity_tlsinspectionpolicy_get]