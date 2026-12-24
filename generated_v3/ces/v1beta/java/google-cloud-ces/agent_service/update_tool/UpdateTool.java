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

// [START ces_v1beta_agentservice_tool_update]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.ExecutionType;
import com.google.cloud.ces.v1beta.Tool;
import com.google.cloud.ces.v1beta.UpdateToolRequest;
import com.google.protobuf.FieldMask;

public class UpdateTool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String toolId = "example-tool_id";
    updateTool(projectId, locationId, appId, toolId);
  }

  public static void updateTool(String projectId, String locationId, String appId, String toolId)
      throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      Tool tool =
          Tool.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/apps/%s/tools/%s",
                      projectId, locationId, appId, toolId))
              .setExecutionType(ExecutionType.SYNCHRONOUS)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("execution_type").build();

      UpdateToolRequest request =
          UpdateToolRequest.newBuilder()
              .setTool(tool)
              .setUpdateMask(updateMask)
              .build();

      Tool response = client.updateTool(request);
      System.out.println("Updated tool: " + response.getName());
    }
  }
}
// [END ces_v1beta_agentservice_tool_update]