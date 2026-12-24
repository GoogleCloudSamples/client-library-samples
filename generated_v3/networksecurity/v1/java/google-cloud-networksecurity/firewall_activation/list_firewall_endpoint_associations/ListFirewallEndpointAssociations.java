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

// [START networksecurity_v1_firewallactivation_firewallendpointassociations_list]
import com.google.cloud.networksecurity.v1.FirewallActivationClient;
import com.google.cloud.networksecurity.v1.FirewallEndpointAssociation;
import java.io.IOException;

public class ListFirewallEndpointAssociations {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1-a";
    listFirewallEndpointAssociations(projectId, locationId);
  }

  public static void listFirewallEndpointAssociations(String projectId, String locationId)
      throws IOException {
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);

    try (FirewallActivationClient client = FirewallActivationClient.create()) {
      int count = 0;
      for (FirewallEndpointAssociation association :
          client.listFirewallEndpointAssociations(parent).iterateAll()) {
        System.out.println("Firewall endpoint association: " + association.getName());
        count++;
      }
      System.out.println("Listed " + count + " firewall endpoint associations in " + parent + ".");
    }
  }
}
// [END networksecurity_v1_firewallactivation_firewallendpointassociations_list]