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

// [START networksecurity_v1_firewallactivation_firewallendpointassociation_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.networksecurity.v1.FirewallActivationClient;
import com.google.cloud.networksecurity.v1.FirewallActivationSettings;
import com.google.cloud.networksecurity.v1.FirewallEndpointAssociation;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

public class CreateFirewallEndpointAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String firewallEndpointAssociationId = "example-firewall-endpoint-association-id";
    String firewallEndpointId = "example-firewall-endpoint";
    String networkId = "example-network";
    createFirewallEndpointAssociation(
        projectId, locationId, firewallEndpointAssociationId, firewallEndpointId, networkId);
  }

  /** Creates a firewall endpoint association for a VPC network and firewall endpoint. */
  public static void createFirewallEndpointAssociation(
      String projectId,
      String locationId,
      String firewallEndpointAssociationId,
      String firewallEndpointId,
      String networkId)
      throws Exception {
    FirewallActivationSettings.Builder settingsBuilder = FirewallActivationSettings.newBuilder();
    settingsBuilder
        .createFirewallEndpointAssociationOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(20))
                    .build()));

    try (FirewallActivationClient client =
        FirewallActivationClient.create(settingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      FirewallEndpointAssociation firewallEndpointAssociation =
          FirewallEndpointAssociation.newBuilder()
              .setNetwork(String.format("projects/%s/global/networks/%s", projectId, networkId))
              .setFirewallEndpoint(
                  String.format(
                      "projects/%s/locations/%s/firewallEndpoints/%s",
                      projectId, locationId, firewallEndpointId))
              .build();

      FirewallEndpointAssociation response =
          client
              .createFirewallEndpointAssociationAsync(
                  parent, firewallEndpointAssociation, firewallEndpointAssociationId)
              .get(20, TimeUnit.MINUTES);

      Instant createTime =
          Instant.ofEpochSecond(
              response.getCreateTime().getSeconds(), response.getCreateTime().getNanos());
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Creation Date: " + createTime);
      System.out.println("Firewall Endpoint: " + response.getFirewallEndpoint());
      System.out.println("Network: " + response.getNetwork());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END networksecurity_v1_firewallactivation_firewallendpointassociation_create]