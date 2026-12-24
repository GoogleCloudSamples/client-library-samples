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

// [START networksecurity_v1_firewallactivation_projectfirewallendpoint_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.networksecurity.v1.CreateFirewallEndpointRequest;
import com.google.cloud.networksecurity.v1.FirewallActivationClient;
import com.google.cloud.networksecurity.v1.FirewallActivationSettings;
import com.google.cloud.networksecurity.v1.FirewallEndpoint;
import java.time.Duration;

public class CreateProjectFirewallEndpoint {

  public static void main(String[] args) throws Exception {
    String firewallEndpointId = "example-firewall-endpoint-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    createProjectFirewallEndpoint(firewallEndpointId, projectId, locationId);
  }

  public static void createProjectFirewallEndpoint(
      String firewallEndpointId, String projectId, String locationId) throws Exception {
    FirewallActivationSettings.Builder settingsBuilder = FirewallActivationSettings.newBuilder();
    settingsBuilder
        .createProjectFirewallEndpointOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setInitialRpcTimeoutDuration(Duration.ofSeconds(60))
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ofSeconds(60))
                    .setTotalTimeoutDuration(Duration.ofMinutes(35))
                    .build()));

    try (FirewallActivationClient client =
        FirewallActivationClient.create(settingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      FirewallEndpoint firewallEndpoint =
          FirewallEndpoint.newBuilder()
              .setDescription("Sample project firewall endpoint")
              .build();

      CreateFirewallEndpointRequest request =
          CreateFirewallEndpointRequest.newBuilder()
              .setParent(parent)
              .setFirewallEndpointId(firewallEndpointId)
              .setFirewallEndpoint(firewallEndpoint)
              .build();

      // Initiates the long-running operation and waits for completion.
      FirewallEndpoint response = client.createProjectFirewallEndpointAsync(request).get();
      System.out.println("Created project firewall endpoint: " + response.getName());
    }
  }
}
// [END networksecurity_v1_firewallactivation_projectfirewallendpoint_create]