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

// [START appengine_v1_firewall_ingressrules_list]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.FirewallClient;
import com.google.appengine.v1.ListIngressRulesRequest;
import com.google.appengine.v1.firewall.FirewallRule;
import java.io.IOException;

public class ListIngressRules {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listIngressRules(projectId);
  }

  public static void listIngressRules(String projectId) throws Exception {
    try (FirewallClient client = FirewallClient.create()) {
      String parent = "apps/" + projectId;
      ListIngressRulesRequest request =
          ListIngressRulesRequest.newBuilder().setParent(parent).build();

      for (FirewallRule rule : client.listIngressRules(request).iterateAll()) {
        System.out.println(
            "Rule priority: "
                + rule.getPriority()
                + ", Action: "
                + rule.getAction()
                + ", Source range: "
                + rule.getSourceRange());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListIngressRules request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_firewall_ingressrules_list]