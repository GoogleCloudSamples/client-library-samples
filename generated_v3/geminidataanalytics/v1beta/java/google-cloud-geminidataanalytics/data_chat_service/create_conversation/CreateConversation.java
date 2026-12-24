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

package com.google.cloud.geminidataanalytics.v1beta;

// [START geminidataanalytics_v1beta_datachatservice_conversation_create]
import com.google.cloud.geminidataanalytics.v1beta.Conversation;
import com.google.cloud.geminidataanalytics.v1beta.CreateConversationRequest;
import com.google.cloud.geminidataanalytics.v1beta.DataChatServiceClient;
import com.google.cloud.geminidataanalytics.v1beta.DataChatServiceSettings;
import java.io.IOException;

public class CreateConversation {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    String conversationId = "example-conversation-id";
    String dataAgentId = "example-data-agent-id";
    createConversation(projectId, locationId, conversationId, dataAgentId);
  }

  public static void createConversation(
      String projectId, String locationId, String conversationId, String dataAgentId)
      throws IOException {
    DataChatServiceSettings settings = DataChatServiceSettings.newHttpJsonBuilder().build();

    try (DataChatServiceClient client = DataChatServiceClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String dataAgent = String.format("%s/dataAgents/%s", parent, dataAgentId);

      Conversation conversation =
          Conversation.newBuilder()
              .addAgents(dataAgent)
              .build();

      CreateConversationRequest request =
          CreateConversationRequest.newBuilder()
              .setParent(parent)
              .setConversationId(conversationId)
              .setConversation(conversation)
              .build();

      Conversation response = client.createConversation(request);
      System.out.println("Created conversation: " + response.getName());
    }
  }
}
// [END geminidataanalytics_v1beta_datachatservice_conversation_create]