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

// [START ces_v1_widgetservice_generate_chat_token]
import com.google.cloud.ces.v1.GenerateChatTokenRequest;
import com.google.cloud.ces.v1.GenerateChatTokenResponse;
import com.google.cloud.ces.v1.WidgetServiceClient;
import com.google.cloud.ces.v1.WidgetServiceSettings;

public class GenerateChatToken {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String deploymentId = "example-deployment-id";
    String sessionId = "example-session-id";
    generateChatToken(projectId, locationId, appId, deploymentId, sessionId);
  }

  public static void generateChatToken(
      String projectId, String locationId, String appId, String deploymentId, String sessionId)
      throws Exception {
    // Initialize client using HTTP/JSON transport that will be closed automatically after use
    WidgetServiceSettings settings = WidgetServiceSettings.newHttpJsonBuilder().build();
    try (WidgetServiceClient client = WidgetServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/sessions/%s",
              projectId, locationId, appId, sessionId);
      String deployment =
          String.format(
              "projects/%s/locations/%s/apps/%s/deployments/%s",
              projectId, locationId, appId, deploymentId);

      GenerateChatTokenRequest request =
          GenerateChatTokenRequest.newBuilder()
              .setName(name)
              .setDeployment(deployment)
              .build();

      GenerateChatTokenResponse response = client.generateChatToken(request);
      System.out.println("Generated chat token: " + response.getChatToken());
    }
  }
}
// [END ces_v1_widgetservice_generate_chat_token]