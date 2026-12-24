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

// [START networkservices_v1_networkservices_gateway_get]
import com.google.cloud.networkservices.v1.Gateway;
import com.google.cloud.networkservices.v1.GatewayName;
import com.google.cloud.networkservices.v1.GetGatewayRequest;
import com.google.cloud.networkservices.v1.NetworkServicesClient;

public class GetGateway {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String gatewayId = "example-gateway-id";
    getGateway(projectId, locationId, gatewayId);
  }

  public static void getGateway(String projectId, String locationId, String gatewayId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name = GatewayName.of(projectId, locationId, gatewayId).toString();
      GetGatewayRequest request = GetGatewayRequest.newBuilder().setName(name).build();

      Gateway gateway = client.getGateway(request);
      System.out.println("Retrieved Gateway: " + gateway.getName());
    }
  }
}
// [END networkservices_v1_networkservices_gateway_get]