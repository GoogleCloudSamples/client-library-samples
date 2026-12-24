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

// [START networksecurity_v1_firewallactivation_firewallendpointassociation_get]
import com.google.cloud.networksecurity.v1.FirewallActivationClient;
import com.google.cloud.networksecurity.v1.FirewallEndpointAssociation;
import com.google.cloud.networksecurity.v1.FirewallEndpointAssociationName;
import java.io.IOException;

public class GetFirewallEndpointAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String firewallEndpointAssociationId = "example-firewall_endpoint_association_id";
    getFirewallEndpointAssociation(projectId, locationId, firewallEndpointAssociationId);
  }

  public static void getFirewallEndpointAssociation(
      String projectId, String locationId, String firewallEndpointAssociationId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (FirewallActivationClient client = FirewallActivationClient.create()) {
      String name =
          FirewallEndpointAssociationName.of(
                  projectId, locationId, firewallEndpointAssociationId)
              .toString();

      FirewallEndpointAssociation response = client.getFirewallEndpointAssociation(name);
      System.out.println("Firewall Endpoint Association retrieved: " + response.getName());
      System.out.println("State: " + response.getState());
      System.out.println("Network: " + response.getNetwork());
      System.out.println("Firewall Endpoint: " + response.getFirewallEndpoint());
    }
  }
}
// [END networksecurity_v1_firewallactivation_firewallendpointassociation_get]