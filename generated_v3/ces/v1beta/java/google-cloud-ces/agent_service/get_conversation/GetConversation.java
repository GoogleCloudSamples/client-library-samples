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

// [START ces_v1beta_agentservice_conversation_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.Conversation;
import com.google.cloud.ces.v1beta.GetConversationRequest;

public class GetConversation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String conversationId = "example-conversation-id";
    getConversation(projectId, locationId, appId, conversationId);
  }

  /**
   * Retrieves details for a specific CES conversation.
   *
   * @param projectId Google Cloud project ID hosting the CES app.
   * @param locationId Google Cloud location where the app resides.
   * @param appId ID of the CES app containing the conversation.
   * @param conversationId ID of the conversation to retrieve.
   */
  public static void getConversation(
      String projectId, String locationId, String appId, String conversationId) throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/conversations/%s",
              projectId, locationId, appId, conversationId);

      GetConversationRequest request = GetConversationRequest.newBuilder().setName(name).build();
      Conversation response = client.getConversation(request);

      System.out.println("Resource ID: " + response.getName());
      if (response.hasStartTime()) {
        System.out.println("Creation Date: " + response.getStartTime().getSeconds());
      }
      System.out.println("Language Code: " + response.getLanguageCode());
      System.out.println("Source: " + response.getSource());
      System.out.println("Turn Count: " + response.getTurnCount());
    } catch (ApiException e) {
      System.err.println(
          "error: getConversation failed for project_id="
              + projectId
              + " location="
              + locationId
              + " app_id="
              + appId
              + " conversation_id="
              + conversationId
              + ": "
              + e.getMessage());
      throw e;
    }
  }
}
// [END ces_v1beta_agentservice_conversation_get]