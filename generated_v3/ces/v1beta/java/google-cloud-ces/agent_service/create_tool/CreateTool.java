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

// [START ces_v1beta_agentservice_tool_create]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.ClientFunction;
import com.google.cloud.ces.v1beta.CreateToolRequest;
import com.google.cloud.ces.v1beta.Tool;

public class CreateTool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us";
    String appId = "example-app-id";
    String toolId = "exampletool1";
    createTool(projectId, locationId, appId, toolId);
  }

  public static void createTool(String projectId, String locationId, String appId, String toolId)
      throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);
      Tool tool =
          Tool.newBuilder()
              .setClientFunction(
                  ClientFunction.newBuilder()
                      .setName("get_weather_data")
                      .setDescription("Retrieves weather data for a specified location")
                      .build())
              .build();

      CreateToolRequest.Builder requestBuilder =
          CreateToolRequest.newBuilder()
              .setParent(parent)
              .setTool(tool);
      if (toolId != null && !toolId.isEmpty()) {
        requestBuilder.setToolId(toolId);
      }
      CreateToolRequest request = requestBuilder.build();

      Tool response = client.createTool(request);
      System.out.println("Created tool: " + response.getName());
    }
  }
}
// [END ces_v1beta_agentservice_tool_create]