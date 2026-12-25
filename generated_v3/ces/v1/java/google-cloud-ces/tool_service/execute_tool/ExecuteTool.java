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

// [START ces_v1_toolservice_execute_tool]
import com.google.cloud.ces.v1.ExecuteToolRequest;
import com.google.cloud.ces.v1.ExecuteToolResponse;
import com.google.cloud.ces.v1.ToolServiceClient;
import com.google.cloud.ces.v1.ToolServiceSettings;

public class ExecuteTool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String toolId = "example-tool-id";
    executeTool(projectId, locationId, appId, toolId);
  }

  /** Executes a CES Tool within a parent App. */
  public static void executeTool(String projectId, String locationId, String appId, String toolId)
      throws Exception {
    // Initialize the client using Application Default Credentials and HTTP/JSON transport
    ToolServiceSettings settings = ToolServiceSettings.newHttpJsonBuilder().build();
    try (ToolServiceClient client = ToolServiceClient.create(settings)) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);
      String tool =
          String.format(
              "projects/%s/locations/%s/apps/%s/tools/%s", projectId, locationId, appId, toolId);

      ExecuteToolRequest request =
          ExecuteToolRequest.newBuilder()
              .setParent(parent)
              .setTool(tool)
              .build();

      ExecuteToolResponse response = client.executeTool(request);
      System.out.println("Tool execution response: " + response);
    }
  }
}
// [END ces_v1_toolservice_execute_tool]