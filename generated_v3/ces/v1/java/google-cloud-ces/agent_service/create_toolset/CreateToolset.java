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

// [START ces_v1_agentservice_toolset_create]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.CreateToolsetRequest;
import com.google.cloud.ces.v1.OpenApiToolset;
import com.google.cloud.ces.v1.Toolset;

public class CreateToolset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String toolsetId = "example-toolset-id";
    createToolset(projectId, locationId, appId, toolsetId);
  }

  public static void createToolset(
      String projectId, String locationId, String appId, String toolsetId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      OpenApiToolset openApiToolset =
          OpenApiToolset.newBuilder()
              .setOpenApiSchema(
                  "{\n"
                      + "  \"openapi\": \"3.0.0\",\n"
                      + "  \"info\": {\n"
                      + "    \"title\": \"Example Service\",\n"
                      + "    \"version\": \"1.0.0\"\n"
                      + "  },\n"
                      + "  \"servers\": [\n"
                      + "    {\n"
                      + "      \"url\": \"https://example.com\"\n"
                      + "    }\n"
                      + "  ],\n"
                      + "  \"paths\": {\n"
                      + "    \"/status\": {\n"
                      + "      \"get\": {\n"
                      + "        \"operationId\": \"getStatus\",\n"
                      + "        \"responses\": {\n"
                      + "          \"200\": {\n"
                      + "            \"description\": \"Service status\"\n"
                      + "          }\n"
                      + "        }\n"
                      + "      }\n"
                      + "    }\n"
                      + "  }\n"
                      + "}")
              .build();

      Toolset toolset =
          Toolset.newBuilder()
              .setDisplayName("Example Toolset")
              .setDescription("Toolset defining OpenAPI operations.")
              .setOpenApiToolset(openApiToolset)
              .build();

      CreateToolsetRequest.Builder requestBuilder =
          CreateToolsetRequest.newBuilder().setParent(parent).setToolset(toolset);
      if (toolsetId != null && !toolsetId.isEmpty()) {
        requestBuilder.setToolsetId(toolsetId);
      }

      Toolset response = client.createToolset(requestBuilder.build());
      System.out.println("Created toolset: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Create time: " + response.getCreateTime());
      }
    }
  }
}
// [END ces_v1_agentservice_toolset_create]