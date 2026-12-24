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

package com.google.appengine.v1;

// [START appengine_v1_firewall_ingressrule_update]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.FirewallClient;
import com.google.appengine.v1.UpdateIngressRuleRequest;
import com.google.appengine.v1.firewall.FirewallRule;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateIngressRule {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String ingressRuleId = "example-ingress-rule-id";
    updateIngressRule(projectId, ingressRuleId);
  }

  public static void updateIngressRule(String projectId, String ingressRuleId) throws IOException {
    try (FirewallClient client = FirewallClient.create()) {
      FirewallRule rule =
          FirewallRule.newBuilder()
              .setDescription("Updated firewall rule description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      UpdateIngressRuleRequest request =
          UpdateIngressRuleRequest.newBuilder()
              .setName(String.format("apps/%s/firewall/ingressRules/%s", projectId, ingressRuleId))
              .setRule(rule)
              .setUpdateMask(updateMask)
              .build();

      FirewallRule response = client.updateIngressRule(request);
      System.out.println("Updated ingress rule with priority: " + response.getPriority());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateIngressRule request failed for ingress rule "
              + ingressRuleId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_firewall_ingressrule_update]