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

package com.google.cloud.contactcenterinsights.v1;

// [START contactcenterinsights_v1_contactcenterinsights_conversation_delete]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ConversationName;
import com.google.cloud.contactcenterinsights.v1.DeleteConversationRequest;

public class DeleteConversation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String conversationId = "example-conversation_id";
    deleteConversation(projectId, locationId, conversationId);
  }

  public static void deleteConversation(
      String projectId, String locationId, String conversationId) throws Exception {
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String name = ConversationName.of(projectId, locationId, conversationId).toString();
      DeleteConversationRequest request =
          DeleteConversationRequest.newBuilder()
              .setName(name)
              .setForce(false)
              .build();

      client.deleteConversation(request);
      System.out.println("Deleted conversation: " + name);
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_conversation_delete]