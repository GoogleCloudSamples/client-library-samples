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

// [START appengine_v1_firewall_ingressrule_create]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.CreateIngressRuleRequest;
import com.google.appengine.v1.FirewallClient;
import com.google.appengine.v1.firewall.FirewallRule;
import java.io.IOException;

public class CreateIngressRule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    createIngressRule(projectId);
  }

  public static void createIngressRule(String projectId) throws Exception {
    try (FirewallClient client = FirewallClient.create()) {
      String parent = "apps/" + projectId;
      FirewallRule rule =
          FirewallRule.newBuilder()
              .setAction(FirewallRule.Action.ALLOW)
              .setSourceRange("192.168.1.0/24")
              .setPriority(1000)
              .setDescription("Allow incoming traffic from example subnet")
              .build();

      CreateIngressRuleRequest request =
          CreateIngressRuleRequest.newBuilder()
              .setParent(parent)
              .setRule(rule)
              .build();

      FirewallRule response = client.createIngressRule(request);
      System.out.println("Created ingress rule with priority: " + response.getPriority());
      System.out.println("Action: " + response.getAction());
      System.out.println("Source range: " + response.getSourceRange());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateIngressRule request failed for rule with priority 1000 in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_firewall_ingressrule_create]