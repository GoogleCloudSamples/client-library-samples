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

// [START networksecurity_v1_networksecurity_gatewaysecuritypolicyrules_list]
import com.google.cloud.networksecurity.v1.GatewaySecurityPolicyRule;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import java.io.IOException;

public class ListGatewaySecurityPolicyRules {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String gatewaySecurityPolicyId = "example-gateway-security-policy-id";
    listGatewaySecurityPolicyRules(projectId, locationId, gatewaySecurityPolicyId);
  }

  public static void listGatewaySecurityPolicyRules(
      String projectId, String locationId, String gatewaySecurityPolicyId) throws Exception {
    // Initialize client that will be automatically closed after use
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/gatewaySecurityPolicies/%s",
              projectId, locationId, gatewaySecurityPolicyId);

      for (GatewaySecurityPolicyRule rule :
          client.listGatewaySecurityPolicyRules(parent).iterateAll()) {
        System.out.printf("Rule Name: %s%n", rule.getName());
        System.out.printf("Priority: %d%n", rule.getPriority());
        System.out.printf("Enabled: %b%n", rule.getEnabled());
        System.out.printf("Session Matcher: %s%n", rule.getSessionMatcher());
      }
    }
  }
}
// [END networksecurity_v1_networksecurity_gatewaysecuritypolicyrules_list]