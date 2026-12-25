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

// [START ces_v1_agentservice_tool_get]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.GetToolRequest;
import com.google.cloud.ces.v1.Tool;
import java.io.IOException;

public class GetTool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String toolId = "example-tool-id";
    getTool(projectId, locationId, appId, toolId);
  }

  public static void getTool(String projectId, String locationId, String appId, String toolId)
      throws Exception {
    // Initialize the client that manages Customer Engagement Suite (CES) agents and tools.
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/tools/%s", projectId, locationId, appId, toolId);

      GetToolRequest request = GetToolRequest.newBuilder().setName(name).build();

      Tool response = client.getTool(request);
      System.out.println("Retrieved tool: " + response.getName());
    }
  }
}
// [END ces_v1_agentservice_tool_get]