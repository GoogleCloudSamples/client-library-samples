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

// [START networkservices_v1_networkservices_agentgateway_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networkservices.v1.AgentGateway;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import java.io.IOException;

public class GetAgentGateway {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String agentGatewayId = "example-agent_gateway_id";
    getAgentGateway(projectId, locationId, agentGatewayId);
  }

  public static void getAgentGateway(String projectId, String locationId, String agentGatewayId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/agentGateways/%s", projectId, locationId, agentGatewayId);

      AgentGateway agentGateway = client.getAgentGateway(name);
      System.out.println("Retrieved AgentGateway: " + agentGateway.getName());
    } catch (NotFoundException e) {
      System.err.println("Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetAgentGateway request failed for agent gateway "
              + agentGatewayId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkservices_v1_networkservices_agentgateway_get]