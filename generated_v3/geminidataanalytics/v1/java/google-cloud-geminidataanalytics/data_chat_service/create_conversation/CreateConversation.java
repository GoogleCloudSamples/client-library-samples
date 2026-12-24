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

package com.google.cloud.geminidataanalytics.v1;

// [START geminidataanalytics_v1_datachatservice_conversation_create]
import com.google.cloud.geminidataanalytics.v1.Conversation;
import com.google.cloud.geminidataanalytics.v1.CreateConversationRequest;
import com.google.cloud.geminidataanalytics.v1.DataChatServiceClient;
import java.io.IOException;

public class CreateConversation {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    String conversationId = "example-conversation-id";
    String dataAgentId = "example-agent-id";
    createConversation(projectId, locationId, conversationId, dataAgentId);
  }

  /** Creates a conversation for a data agent. */
  public static void createConversation(
      String projectId, String locationId, String conversationId, String dataAgentId)
      throws IOException {
    // Initialize client with Application Default Credentials
    try (DataChatServiceClient client = DataChatServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String agentName =
          String.format("projects/%s/locations/%s/dataAgents/%s", projectId, locationId, dataAgentId);

      Conversation conversation =
          Conversation.newBuilder()
              .setTitle("Example Conversation")
              .addAgents(agentName)
              .build();

      CreateConversationRequest request =
          CreateConversationRequest.newBuilder()
              .setParent(parent)
              .setConversationId(conversationId)
              .setConversation(conversation)
              .build();

      Conversation response = client.createConversation(request);
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getTitle());
      System.out.println("Creation Date: " + response.getCreateTime());
      System.out.println("Agents: " + response.getAgentsList());
    }
  }
}
// [END geminidataanalytics_v1_datachatservice_conversation_create]