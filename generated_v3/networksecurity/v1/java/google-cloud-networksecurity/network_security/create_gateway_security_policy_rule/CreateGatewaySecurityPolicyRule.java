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

// [START networksecurity_v1_networksecurity_gatewaysecuritypolicyrule_create]
import com.google.cloud.networksecurity.v1.GatewaySecurityPolicyRule;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateGatewaySecurityPolicyRule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String gatewaySecurityPolicyId = "example-gateway_security_policy_id";
    String gatewaySecurityPolicyRuleId = "example-gateway_security_policy_rule_id";
    createGatewaySecurityPolicyRule(
        projectId, locationId, gatewaySecurityPolicyId, gatewaySecurityPolicyRuleId);
  }

  public static void createGatewaySecurityPolicyRule(
      String projectId,
      String locationId,
      String gatewaySecurityPolicyId,
      String gatewaySecurityPolicyRuleId)
      throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/gatewaySecurityPolicies/%s",
              projectId, locationId, gatewaySecurityPolicyId);

      GatewaySecurityPolicyRule gatewaySecurityPolicyRule =
          GatewaySecurityPolicyRule.newBuilder()
              .setEnabled(true)
              .setPriority(100)
              .setSessionMatcher("host() == 'example.com'")
              .setBasicProfile(GatewaySecurityPolicyRule.BasicProfile.ALLOW)
              .setDescription("Allow traffic matching the session criteria")
              .build();

      GatewaySecurityPolicyRule response =
          client
              .createGatewaySecurityPolicyRuleAsync(
                  parent, gatewaySecurityPolicyRule, gatewaySecurityPolicyRuleId)
              .get();

      System.out.println("Created gateway security policy rule: " + response.getName());
    }
  }
}
// [END networksecurity_v1_networksecurity_gatewaysecuritypolicyrule_create]