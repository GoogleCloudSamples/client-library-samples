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

package com.google.cloud.ces.v1beta;

// [START ces_v1beta_agentservice_agent_create]
import com.google.cloud.ces.v1beta.Agent;
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.CreateAgentRequest;

public class CreateAgent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String agentId = "example-agent-id";
    createAgent(projectId, locationId, appId, agentId);
  }

  /** Creates a new agent in the specified CES app. */
  public static void createAgent(
      String projectId, String locationId, String appId, String agentId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);
      Agent agent =
          Agent.newBuilder()
              .setDisplayName("Customer Support Agent")
              .setDescription("Handles customer inquiries")
              .build();

      CreateAgentRequest.Builder requestBuilder =
          CreateAgentRequest.newBuilder().setParent(parent).setAgent(agent);
      if (agentId != null && !agentId.isEmpty()) {
        requestBuilder.setAgentId(agentId);
      }

      Agent response = client.createAgent(requestBuilder.build());
      System.out.println("Created agent: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println("Create time: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Description: " + response.getDescription());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END ces_v1beta_agentservice_agent_create]