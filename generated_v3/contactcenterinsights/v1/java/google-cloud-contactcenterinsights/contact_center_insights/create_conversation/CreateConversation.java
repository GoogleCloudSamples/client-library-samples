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

// [START contactcenterinsights_v1_contactcenterinsights_conversation_create]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsSettings;
import com.google.cloud.contactcenterinsights.v1.Conversation;
import com.google.cloud.contactcenterinsights.v1.ConversationDataSource;
import com.google.cloud.contactcenterinsights.v1.GcsSource;
import com.google.cloud.contactcenterinsights.v1.LocationName;

public class CreateConversation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String conversationId = "example-conversation-id";
    String transcriptUri = "gs://example-bucket/transcript.json";
    createConversation(projectId, locationId, conversationId, transcriptUri);
  }

  /** Creates a Contact Center Insights conversation from a Cloud Storage transcript. */
  public static void createConversation(
      String projectId, String locationId, String conversationId, String transcriptUri)
      throws Exception {
    ContactCenterInsightsSettings settings =
        ContactCenterInsightsSettings.newBuilder()
            .setEndpoint(String.format("%s-contactcenterinsights.googleapis.com:443", locationId))
            .build();

    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create(settings)) {
      String parent = LocationName.of(projectId, locationId).toString();
      GcsSource gcsSource = GcsSource.newBuilder().setTranscriptUri(transcriptUri).build();
      ConversationDataSource dataSource =
          ConversationDataSource.newBuilder().setGcsSource(gcsSource).build();
      Conversation conversation =
          Conversation.newBuilder()
              .setDataSource(dataSource)
              .setMedium(Conversation.Medium.CHAT)
              .build();

      Conversation response = client.createConversation(parent, conversation, conversationId);
      System.out.println("Created conversation: " + response.getName());
      System.out.println("Create time: " + response.getCreateTime());
      System.out.println("Medium: " + response.getMedium());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_conversation_create]