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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_networkservices_gateway_update]
import com.google.cloud.networkservices.v1.Gateway;
import com.google.cloud.networkservices.v1.GatewayName;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateGateway {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String gatewayId = "example-gateway-id";
    updateGateway(projectId, locationId, gatewayId);
  }

  public static void updateGateway(String projectId, String locationId, String gatewayId)
      throws Exception {
    // Initialize the client to interact with the Network Services API using Application Default Credentials
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      GatewayName gatewayName = GatewayName.of(projectId, locationId, gatewayId);
      Gateway existingGateway = client.getGateway(gatewayName);
      Gateway gateway =
          existingGateway.toBuilder()
              .setDescription("Updated description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Submit the update request and wait for the long-running operation to finish
      Gateway updatedGateway = client.updateGatewayAsync(gateway, updateMask).get(3, TimeUnit.MINUTES);

      System.out.println("Updated Gateway: " + updatedGateway.getName());
      System.out.println("Description: " + updatedGateway.getDescription());
    }
  }
}
// [END networkservices_v1_networkservices_gateway_update]