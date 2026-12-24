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

// [START networkservices_v1_networkservices_agentgateway_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1.AgentGateway;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateAgentGateway {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String agentGatewayId = "example-agent_gateway_id";
    createAgentGateway(projectId, locationId, agentGatewayId);
  }

  public static void createAgentGateway(
      String projectId, String locationId, String agentGatewayId) throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      AgentGateway agentGateway =
          AgentGateway.newBuilder()
              .setDescription("Sample Agent Gateway")
              .setGoogleManaged(
                  AgentGateway.GoogleManaged.newBuilder()
                      .setGovernedAccessPath(
                          AgentGateway.GoogleManaged.GovernedAccessPath.AGENT_TO_ANYWHERE)
                      .build())
              .build();

      // CreateAgentGateway is a long-running operation; wait for it to complete.
      AgentGateway response =
          client.createAgentGatewayAsync(parent, agentGateway, agentGatewayId)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Agent Gateway created: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the resource identifier is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateAgentGateway request failed for agent gateway "
              + agentGatewayId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof AlreadyExistsException) {
        System.err.println(
            "Error: Verify that the resource identifier is unique: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: CreateAgentGateway request failed for agent gateway "
                + agentGatewayId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: CreateAgentGateway operation failed for agent gateway "
                + agentGatewayId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: CreateAgentGateway operation was interrupted for agent gateway "
              + agentGatewayId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: CreateAgentGateway operation timed out for agent gateway "
              + agentGatewayId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize NetworkServicesClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkservices_v1_networkservices_agentgateway_create]