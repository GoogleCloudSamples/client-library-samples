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

package com.google.cloud.ces.v1;

// [START ces_v1_agentservice_agent_delete]
import com.google.cloud.ces.v1.AgentName;
import com.google.cloud.ces.v1.AgentServiceClient;

public class DeleteAgent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us";
    String appId = "example-app-id";
    String agentId = "example-agent-id";
    deleteAgent(projectId, locationId, appId, agentId);
  }

  /** Deletes an agent in the specified app. */
  public static void deleteAgent(
      String projectId, String locationId, String appId, String agentId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String name = AgentName.of(projectId, locationId, appId, agentId).toString();
      client.deleteAgent(name);
      System.out.println("Deleted agent: " + name);
    }
  }
}
// [END ces_v1_agentservice_agent_delete]