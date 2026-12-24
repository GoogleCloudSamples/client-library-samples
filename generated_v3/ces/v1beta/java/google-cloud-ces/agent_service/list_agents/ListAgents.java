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

// [START ces_v1beta_agentservice_agents_list]
import com.google.cloud.ces.v1beta.Agent;
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.ListAgentsRequest;

public class ListAgents {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    listAgents(projectId, locationId, appId);
  }

  /** Lists agents for a CES app in the specified project and location. */
  public static void listAgents(String projectId, String locationId, String appId)
      throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      ListAgentsRequest request = ListAgentsRequest.newBuilder().setParent(parent).build();

      for (Agent agent : client.listAgents(request).iterateAll()) {
        System.out.println("Agent name: " + agent.getName());
        System.out.println("Agent display name: " + agent.getDisplayName());
      }
    }
  }
}
// [END ces_v1beta_agentservice_agents_list]