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

// [START ces_v1_agentservice_toolset_update]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.Toolset;
import com.google.protobuf.FieldMask;
import java.time.Instant;

public class UpdateToolset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String toolsetId = "example-toolset_id";
    updateToolset(projectId, locationId, appId, toolsetId);
  }

  /** Updates the description of an existing CES toolset. */
  public static void updateToolset(
      String projectId, String locationId, String appId, String toolsetId) throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String toolsetName =
          String.format(
              "projects/%s/locations/%s/apps/%s/toolsets/%s",
              projectId, locationId, appId, toolsetId);

      Toolset toolset =
          Toolset.newBuilder()
              .setName(toolsetName)
              .setDescription("Updated toolset description")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Toolset response = client.updateToolset(toolset, updateMask);
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println(
            "Creation Date: "
                + Instant.ofEpochSecond(
                    response.getCreateTime().getSeconds(), response.getCreateTime().getNanos()));
      }
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END ces_v1_agentservice_toolset_update]