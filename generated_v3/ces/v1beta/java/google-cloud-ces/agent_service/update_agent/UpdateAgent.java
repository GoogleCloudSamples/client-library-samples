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

// [START ces_v1beta_agentservice_agent_update]
import com.google.cloud.ces.v1beta.Agent;
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.protobuf.FieldMask;

public class UpdateAgent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String agentId = "example-agent_id";
    updateAgent(projectId, locationId, appId, agentId);
  }

  /** Updates the description of an existing CES agent. */
  public static void updateAgent(
      String projectId, String locationId, String appId, String agentId) throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      Agent agent =
          Agent.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/apps/%s/agents/%s",
                      projectId, locationId, appId, agentId))
              .setDescription("Updated description for the conversational agent")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Agent response = client.updateAgent(agent, updateMask);
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Creation Date: " + response.getCreateTime());
      }
      System.out.println("Description: " + response.getDescription());
      if (response.hasUpdateTime()) {
        System.out.println("Update Time: " + response.getUpdateTime());
      }
    }
  }
}
// [END ces_v1beta_agentservice_agent_update]