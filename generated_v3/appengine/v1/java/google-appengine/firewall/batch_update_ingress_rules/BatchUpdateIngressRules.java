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

// [START appengine_v1_firewall_ingressrules_batchupdate]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.BatchUpdateIngressRulesRequest;
import com.google.appengine.v1.BatchUpdateIngressRulesResponse;
import com.google.appengine.v1.FirewallClient;
import com.google.appengine.v1.firewall.FirewallRule;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class BatchUpdateIngressRules {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    batchUpdateIngressRules(projectId);
  }

  public static void batchUpdateIngressRules(String projectId) throws Exception {
    try (FirewallClient client = FirewallClient.create()) {
      // Construct the resource name for firewall ingress rules
      String name = String.format("apps/%s/firewall/ingressRules", projectId);

      // Define the replacement ingress rules
      FirewallRule rule =
          FirewallRule.newBuilder()
              .setPriority(1000)
              .setAction(FirewallRule.Action.ALLOW)
              .setSourceRange("192.0.2.0/24")
              .setDescription("Allow traffic from demo subnet")
              .build();
      List<FirewallRule> ingressRules = Collections.singletonList(rule);

      BatchUpdateIngressRulesRequest request =
          BatchUpdateIngressRulesRequest.newBuilder()
              .setName(name)
              .addAllIngressRules(ingressRules)
              .build();

      BatchUpdateIngressRulesResponse response = client.batchUpdateIngressRules(request);

      System.out.printf("Successfully updated %d ingress rule(s).%n", response.getIngressRulesCount());
      for (FirewallRule updatedRule : response.getIngressRulesList()) {
        System.out.printf(
            "Priority: %d, Action: %s, Source: %s, Description: %s%n",
            updatedRule.getPriority(),
            updatedRule.getAction(),
            updatedRule.getSourceRange(),
            updatedRule.getDescription());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchUpdateIngressRules request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create FirewallClient: " + e.getMessage());
    }
  }
}
// [END appengine_v1_firewall_ingressrules_batchupdate]