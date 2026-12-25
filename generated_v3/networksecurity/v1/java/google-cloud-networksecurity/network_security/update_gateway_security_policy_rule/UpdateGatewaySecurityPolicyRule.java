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

// [START networksecurity_v1_networksecurity_gatewaysecuritypolicyrule_update]
import com.google.cloud.networksecurity.v1.GatewaySecurityPolicyRule;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateGatewaySecurityPolicyRule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String gatewaySecurityPolicyId = "example-gateway_security_policy_id";
    String ruleId = "example-rule_id";
    updateGatewaySecurityPolicyRule(projectId, locationId, gatewaySecurityPolicyId, ruleId);
  }

  public static void updateGatewaySecurityPolicyRule(
      String projectId, String locationId, String gatewaySecurityPolicyId, String ruleId)
      throws IOException, ExecutionException, InterruptedException {
    // Initialize client that will be used to send requests.
    // This client only needs to be created once, and can be reused for multiple requests.
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String rulePath =
          String.format(
              "projects/%s/locations/%s/gatewaySecurityPolicies/%s/rules/%s",
              projectId, locationId, gatewaySecurityPolicyId, ruleId);

      GatewaySecurityPolicyRule gatewaySecurityPolicyRule =
          GatewaySecurityPolicyRule.newBuilder()
              .setName(rulePath)
              .setDescription("Updated Gateway Security Policy Rule description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Wait for the long-running operation to complete.
      GatewaySecurityPolicyRule response =
          client.updateGatewaySecurityPolicyRuleAsync(gatewaySecurityPolicyRule, updateMask).get();

      System.out.println("Updated Gateway Security Policy Rule: " + response.getName());
    }
  }
}
// [END networksecurity_v1_networksecurity_gatewaysecuritypolicyrule_update]