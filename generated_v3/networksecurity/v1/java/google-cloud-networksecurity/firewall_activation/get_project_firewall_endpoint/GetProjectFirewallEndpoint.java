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

// [START networksecurity_v1_firewallactivation_projectfirewallendpoint_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networksecurity.v1.FirewallActivationClient;
import com.google.cloud.networksecurity.v1.FirewallEndpoint;

public class GetProjectFirewallEndpoint {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String firewallEndpointId = "example-firewall-endpoint-id";
    getProjectFirewallEndpoint(projectId, locationId, firewallEndpointId);
  }

  public static void getProjectFirewallEndpoint(
      String projectId, String locationId, String firewallEndpointId) throws Exception {
    // Initialize the client that manages network security firewall activation operations.
    try (FirewallActivationClient client = FirewallActivationClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/firewallEndpoints/%s",
              projectId, locationId, firewallEndpointId);

      FirewallEndpoint response = client.getProjectFirewallEndpoint(name);
      System.out.println("Retrieved firewall endpoint: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetProjectFirewallEndpoint request failed for firewall endpoint %s in project %s and location %s: %s",
              firewallEndpointId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END networksecurity_v1_firewallactivation_projectfirewallendpoint_get]