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

// [START geminidataanalytics_v1beta_datachatservice_conversation_get]
import com.google.cloud.geminidataanalytics.v1beta.Conversation;
import com.google.cloud.geminidataanalytics.v1beta.DataChatServiceClient;
import com.google.cloud.geminidataanalytics.v1beta.GetConversationRequest;
import java.io.IOException;

public class GetConversation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String conversationId = "example-conversation_id";
    getConversation(projectId, locationId, conversationId);
  }

  public static void getConversation(String projectId, String locationId, String conversationId)
      throws Exception {
    try (DataChatServiceClient client = DataChatServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/conversations/%s", projectId, locationId, conversationId);

      GetConversationRequest request = GetConversationRequest.newBuilder().setName(name).build();
      Conversation response = client.getConversation(request);

      System.out.println("Retrieved conversation: " + response.getName());
    }
  }
}
// [END geminidataanalytics_v1beta_datachatservice_conversation_get]