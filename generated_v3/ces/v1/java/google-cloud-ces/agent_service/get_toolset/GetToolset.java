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

// [START ces_v1_agentservice_toolset_get]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.GetToolsetRequest;
import com.google.cloud.ces.v1.Toolset;
import com.google.cloud.ces.v1.ToolsetName;

public class GetToolset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String toolsetId = "example-toolset_id";
    getToolset(projectId, locationId, appId, toolsetId);
  }

  public static void getToolset(
      String projectId, String locationId, String appId, String toolsetId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String name = ToolsetName.of(projectId, locationId, appId, toolsetId).toString();
      GetToolsetRequest request = GetToolsetRequest.newBuilder().setName(name).build();
      Toolset response = client.getToolset(request);
      System.out.println("Retrieved toolset: " + response.getName());
    }
  }
}
// [END ces_v1_agentservice_toolset_get]