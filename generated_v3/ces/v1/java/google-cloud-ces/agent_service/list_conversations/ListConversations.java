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

// [START ces_v1_agentservice_conversations_list]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.Conversation;
import com.google.cloud.ces.v1.ListConversationsRequest;
import java.io.IOException;

public class ListConversations {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    listConversations(projectId, locationId, appId);
  }

  public static void listConversations(String projectId, String locationId, String appId)
      throws IOException {
    // Initialize client with HTTP/JSON transport within try-with-resources
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      ListConversationsRequest request =
          ListConversationsRequest.newBuilder().setParent(parent).build();

      int count = 0;
      for (Conversation conversation : client.listConversations(request).iterateAll()) {
        count++;
        System.out.println("Resource ID: " + conversation.getName());
        if (conversation.hasStartTime()) {
          System.out.println("Creation Date: " + conversation.getStartTime().getSeconds());
        }
        System.out.println("Language Code: " + conversation.getLanguageCode());
        System.out.println("Source: " + conversation.getSource());
        System.out.println("Turn Count: " + conversation.getTurnCount());
      }
      System.out.println("Total conversations: " + count);
    }
  }
}
// [END ces_v1_agentservice_conversations_list]