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

// [START geminidataanalytics_v1_datachatservice_conversation_delete]
import com.google.cloud.geminidataanalytics.v1.DataChatServiceClient;
import com.google.cloud.geminidataanalytics.v1.DeleteConversationRequest;
import java.io.IOException;

public class DeleteConversation {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String conversationId = "example-conversation-id";
    deleteConversation(projectId, locationId, conversationId);
  }

  public static void deleteConversation(String projectId, String locationId, String conversationId)
      throws IOException {
    try (DataChatServiceClient client = DataChatServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/conversations/%s", projectId, locationId, conversationId);

      DeleteConversationRequest request =
          DeleteConversationRequest.newBuilder().setName(name).build();

      client.deleteConversation(request);
      System.out.println("Deleted conversation: " + name);
    }
  }
}
// [END geminidataanalytics_v1_datachatservice_conversation_delete]