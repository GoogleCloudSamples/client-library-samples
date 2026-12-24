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

// [START appengine_v1_firewall_ingressrule_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.appengine.v1.DeleteIngressRuleRequest;
import com.google.appengine.v1.FirewallClient;

public class DeleteIngressRule {

  public static void main(String[] args) throws Exception {
    // The Google Cloud project ID hosting the App Engine application
    String projectId = "example-project_id";
    // The priority or identifier of the existing firewall ingress rule to delete
    String ingressRuleId = "example-ingress_rule_id";
    deleteIngressRule(projectId, ingressRuleId);
  }

  // Deletes a specific firewall ingress rule from the App Engine application.
  public static void deleteIngressRule(String projectId, String ingressRuleId) throws Exception {
    try (FirewallClient client = FirewallClient.create()) {
      // Construct the relative resource path for the firewall rule
      String name = String.format("apps/%s/firewall/ingressRules/%s", projectId, ingressRuleId);

      DeleteIngressRuleRequest request =
          DeleteIngressRuleRequest.newBuilder().setName(name).build();

      try {
        client.deleteIngressRule(request);
        System.out.println("Deleted ingress rule: " + ingressRuleId);
      } catch (NotFoundException e) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
      } catch (ApiException e) {
        System.err.println(
            "Error: DeleteIngressRule request failed for ingress rule "
                + ingressRuleId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END appengine_v1_firewall_ingressrule_delete]