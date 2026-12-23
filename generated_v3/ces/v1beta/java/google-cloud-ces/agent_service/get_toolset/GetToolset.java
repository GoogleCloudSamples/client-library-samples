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

// [START ces_v1beta_agentservice_toolset_get]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.GetToolsetRequest;
import com.google.cloud.ces.v1beta.Toolset;
import java.io.IOException;

public class GetToolset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String toolsetId = "example-toolset-id";
    getToolset(projectId, locationId, appId, toolsetId);
  }

  /** Retrieves a CES toolset by resource name. */
  public static void getToolset(
      String projectId, String locationId, String appId, String toolsetId) throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/toolsets/%s",
              projectId, locationId, appId, toolsetId);

      GetToolsetRequest request = GetToolsetRequest.newBuilder().setName(name).build();

      Toolset response = client.getToolset(request);
      System.out.println("Retrieved toolset: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Create time: " + response.getCreateTime().getSeconds());
      }
    }
  }
}
// [END ces_v1beta_agentservice_toolset_get]