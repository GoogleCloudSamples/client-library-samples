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

// [START appengine_v1_firewall_ingressrule_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.appengine.v1.FirewallClient;
import com.google.appengine.v1.GetIngressRuleRequest;
import com.google.appengine.v1.firewall.FirewallRule;
import java.io.IOException;

public class GetIngressRule {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String ingressRuleId = "100";
    getIngressRule(projectId, ingressRuleId);
  }

  public static void getIngressRule(String projectId, String ingressRuleId) {
    try (FirewallClient client = FirewallClient.create()) {
      String name = String.format("apps/%s/firewall/ingressRules/%s", projectId, ingressRuleId);

      GetIngressRuleRequest request = GetIngressRuleRequest.newBuilder().setName(name).build();
      FirewallRule response = client.getIngressRule(request);

      System.out.println("Ingress rule priority: " + response.getPriority());
      System.out.println("Action: " + response.getAction());
      System.out.println("Source range: " + response.getSourceRange());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetIngressRule request failed for rule "
              + ingressRuleId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create FirewallClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_firewall_ingressrule_get]