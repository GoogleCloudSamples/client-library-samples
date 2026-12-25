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

// [START networkservices_v1_networkservices_agentgateway_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1.AgentGateway;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateAgentGateway {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String agentGatewayId = "example-agent-gateway-id";
    updateAgentGateway(projectId, locationId, agentGatewayId);
  }

  public static void updateAgentGateway(
      String projectId, String locationId, String agentGatewayId) throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      AgentGateway agentGateway =
          AgentGateway.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/agentGateways/%s",
                      projectId, locationId, agentGatewayId))
              .setDescription("Updated description for the Agent Gateway")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      AgentGateway response =
          client.updateAgentGatewayAsync(agentGateway, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated Agent Gateway: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateAgentGateway request failed for agent gateway "
              + agentGatewayId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkservices_v1_networkservices_agentgateway_update]