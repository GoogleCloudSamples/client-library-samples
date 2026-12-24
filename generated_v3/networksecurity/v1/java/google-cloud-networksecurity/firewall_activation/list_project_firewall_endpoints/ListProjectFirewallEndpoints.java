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

// [START networksecurity_v1_firewallactivation_projectfirewallendpoints_list]
import com.google.cloud.networksecurity.v1.FirewallActivationClient;
import com.google.cloud.networksecurity.v1.FirewallEndpoint;
import com.google.cloud.networksecurity.v1.ListFirewallEndpointsRequest;
import java.io.IOException;

public class ListProjectFirewallEndpoints {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listProjectFirewallEndpoints(projectId, locationId);
  }

  /** Lists firewall endpoints in the specified Google Cloud project and location. */
  public static void listProjectFirewallEndpoints(String projectId, String locationId)
      throws IOException {
    try (FirewallActivationClient client = FirewallActivationClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListFirewallEndpointsRequest request =
          ListFirewallEndpointsRequest.newBuilder().setParent(parent).build();

      int count = 0;
      for (FirewallEndpoint endpoint : client.listProjectFirewallEndpoints(request).iterateAll()) {
        System.out.println("Firewall endpoint: " + endpoint.getName());
        count++;
      }
      System.out.println("Total firewall endpoints: " + count);
    }
  }
}
// [END networksecurity_v1_firewallactivation_projectfirewallendpoints_list]