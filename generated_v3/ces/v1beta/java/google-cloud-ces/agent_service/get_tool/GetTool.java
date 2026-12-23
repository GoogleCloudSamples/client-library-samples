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

// [START ces_v1beta_agentservice_tool_get]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.GetToolRequest;
import com.google.cloud.ces.v1beta.Tool;

public class GetTool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "us";
    String appId = "example-app_id";
    String toolId = "example-tool_id";
    getTool(projectId, locationId, appId, toolId);
  }

  /** Retrieves a CES tool by project, location, app, and tool ID. */
  public static void getTool(String projectId, String locationId, String appId, String toolId)
      throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/tools/%s", projectId, locationId, appId, toolId);
      GetToolRequest request = GetToolRequest.newBuilder().setName(name).build();
      Tool response = client.getTool(request);
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Creation Date: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Execution Type: " + response.getExecutionType());
      System.out.println("Tool Type: " + response.getToolTypeCase());
    }
  }
}
// [END ces_v1beta_agentservice_tool_get]