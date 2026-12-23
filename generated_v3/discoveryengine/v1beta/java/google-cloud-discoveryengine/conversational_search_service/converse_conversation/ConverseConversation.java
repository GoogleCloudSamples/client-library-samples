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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_conversationalsearchservice_converse_conversation]
import com.google.cloud.discoveryengine.v1beta.ConversationalSearchServiceClient;
import com.google.cloud.discoveryengine.v1beta.ConverseConversationRequest;
import com.google.cloud.discoveryengine.v1beta.ConverseConversationResponse;
import com.google.cloud.discoveryengine.v1beta.TextInput;

public class ConverseConversation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String conversationId = "example-conversation-id";
    converseConversation(projectId, locationId, dataStoreId, conversationId);
  }

  public static void converseConversation(
      String projectId, String locationId, String dataStoreId, String conversationId)
      throws Exception {
    try (ConversationalSearchServiceClient client = ConversationalSearchServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataStores/%s/conversations/%s",
              projectId, locationId, dataStoreId, conversationId);
      TextInput query = TextInput.newBuilder().setInput("What is Vertex AI Search?").build();

      ConverseConversationRequest request =
          ConverseConversationRequest.newBuilder().setName(name).setQuery(query).build();

      ConverseConversationResponse response = client.converseConversation(request);

      System.out.println("Conversation reply: " + response.getReply().getReply());
    }
  }
}
// [END discoveryengine_v1beta_conversationalsearchservice_converse_conversation]