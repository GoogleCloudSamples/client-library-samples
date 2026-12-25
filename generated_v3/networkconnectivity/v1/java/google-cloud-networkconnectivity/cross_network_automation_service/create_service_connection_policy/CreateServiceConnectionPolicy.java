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

package com.google.cloud.networkconnectivity.v1;

// [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicy_create]
import com.google.cloud.networkconnectivity.v1.CrossNetworkAutomationServiceClient;
import com.google.cloud.networkconnectivity.v1.ServiceConnectionPolicy;

public class CreateServiceConnectionPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String serviceConnectionPolicyId = "example-service_connection_policy_id";
    String networkId = "example-network_id";
    String subnetworkId = "example-subnetwork_id";
    createServiceConnectionPolicy(
        projectId, locationId, serviceConnectionPolicyId, networkId, subnetworkId);
  }

  public static void createServiceConnectionPolicy(
      String projectId,
      String locationId,
      String serviceConnectionPolicyId,
      String networkId,
      String subnetworkId)
      throws Exception {
    try (CrossNetworkAutomationServiceClient client =
        CrossNetworkAutomationServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      String subnetwork =
          String.format(
              "projects/%s/regions/%s/subnetworks/%s", projectId, locationId, subnetworkId);
      String allowedProducerHierarchy = String.format("projects/%s", projectId);
      ServiceConnectionPolicy.PscConfig pscConfig =
          ServiceConnectionPolicy.PscConfig.newBuilder()
              .addSubnetworks(subnetwork)
              .setProducerInstanceLocation(
                  ServiceConnectionPolicy.PscConfig.ProducerInstanceLocation
                      .CUSTOM_RESOURCE_HIERARCHY_LEVELS)
              .addAllowedGoogleProducersResourceHierarchyLevel(allowedProducerHierarchy)
              .build();

      String network = String.format("projects/%s/global/networks/%s", projectId, networkId);
      ServiceConnectionPolicy serviceConnectionPolicy =
          ServiceConnectionPolicy.newBuilder()
              .setNetwork(network)
              .setServiceClass("gcp-memorystore-redis")
              .setPscConfig(pscConfig)
              .build();

      // CreateServiceConnectionPolicy is a long-running operation; wait for it to complete.
      ServiceConnectionPolicy response =
          client
              .createServiceConnectionPolicyAsync(
                  parent, serviceConnectionPolicy, serviceConnectionPolicyId)
              .get();

      System.out.println("Service connection policy created: " + response.getName());
    }
  }
}
// [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicy_create]