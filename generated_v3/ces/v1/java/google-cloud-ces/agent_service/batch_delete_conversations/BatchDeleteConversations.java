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

// [START ces_v1_agentservice_conversations_batchdelete]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.BatchDeleteConversationsRequest;
import com.google.cloud.ces.v1.BatchDeleteConversationsResponse;
import java.util.concurrent.TimeUnit;

public class BatchDeleteConversations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String conversationId = "example-conversation_id";
    batchDeleteConversations(projectId, locationId, appId, conversationId);
  }

  /** Batch deletes conversations in a CES app. */
  public static void batchDeleteConversations(
      String projectId, String locationId, String appId, String conversationId) throws Exception {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);
      String conversations =
          String.format(
              "projects/%s/locations/%s/apps/%s/conversations/%s",
              projectId, locationId, appId, conversationId);

      BatchDeleteConversationsRequest request =
          BatchDeleteConversationsRequest.newBuilder()
              .setParent(parent)
              .addConversations(conversations)
              .build();

      // Wait for the long-running operation to finish
      BatchDeleteConversationsResponse response =
          client.batchDeleteConversationsAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted conversations: " + response.getDeletedConversationsList());
      System.out.println("Deleted count: " + response.getDeletedConversationsCount());
      if (!response.getFailedConversationsList().isEmpty()) {
        throw new RuntimeException(
            "Batch delete did not delete all conversations: "
                + response.getFailedConversationsList());
      }
    }
  }
}
// [END ces_v1_agentservice_conversations_batchdelete]