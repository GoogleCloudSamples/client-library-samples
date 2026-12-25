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

// [START networksecurity_v1_intercept_interceptendpointgroupassociation_create]
import com.google.cloud.networksecurity.v1.CreateInterceptEndpointGroupAssociationRequest;
import com.google.cloud.networksecurity.v1.InterceptClient;
import com.google.cloud.networksecurity.v1.InterceptEndpointGroupAssociation;
import com.google.cloud.networksecurity.v1.InterceptSettings;

public class CreateInterceptEndpointGroupAssociation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String interceptEndpointGroupAssociationId = "example-intercept_endpoint_group_association_id";
    String interceptEndpointGroupId = "example-intercept_endpoint_group_id";
    String networkId = "example-network_id";
    createInterceptEndpointGroupAssociation(
        projectId,
        locationId,
        interceptEndpointGroupAssociationId,
        interceptEndpointGroupId,
        networkId);
  }

  /**
   * Creates an intercept endpoint group association between a VPC network and an endpoint group.
   */
  public static void createInterceptEndpointGroupAssociation(
      String projectId,
      String locationId,
      String interceptEndpointGroupAssociationId,
      String interceptEndpointGroupId,
      String networkId)
      throws Exception {
    InterceptSettings settings =
        InterceptSettings.newBuilder()
            .setTransportChannelProvider(
                InterceptSettings.defaultGrpcTransportProviderBuilder()
                    .setMaxInboundMetadataSize(65536)
                    .build())
            .build();
    try (InterceptClient client = InterceptClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      InterceptEndpointGroupAssociation interceptEndpointGroupAssociation =
          InterceptEndpointGroupAssociation.newBuilder()
              .setInterceptEndpointGroup(
                  String.format(
                      "projects/%s/locations/%s/interceptEndpointGroups/%s",
                      projectId, locationId, interceptEndpointGroupId))
              .setNetwork(String.format("projects/%s/global/networks/%s", projectId, networkId))
              .build();

      CreateInterceptEndpointGroupAssociationRequest.Builder requestBuilder =
          CreateInterceptEndpointGroupAssociationRequest.newBuilder()
              .setParent(parent)
              .setInterceptEndpointGroupAssociation(interceptEndpointGroupAssociation);
      if (interceptEndpointGroupAssociationId != null
          && !interceptEndpointGroupAssociationId.isEmpty()) {
        requestBuilder.setInterceptEndpointGroupAssociationId(
            interceptEndpointGroupAssociationId);
      }

      InterceptEndpointGroupAssociation response =
          client.createInterceptEndpointGroupAssociationAsync(requestBuilder.build()).get();

      System.out.println("Resource ID: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println("Creation Date: " + response.getCreateTime());
      }
      System.out.println("Intercept Endpoint Group: " + response.getInterceptEndpointGroup());
      System.out.println("Network: " + response.getNetwork());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END networksecurity_v1_intercept_interceptendpointgroupassociation_create]