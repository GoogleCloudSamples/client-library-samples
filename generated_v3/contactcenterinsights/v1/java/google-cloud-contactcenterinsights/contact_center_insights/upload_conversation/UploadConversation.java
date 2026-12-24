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

// [START contactcenterinsights_v1_contactcenterinsights_upload_conversation]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsSettings;
import com.google.cloud.contactcenterinsights.v1.Conversation;
import com.google.cloud.contactcenterinsights.v1.ConversationDataSource;
import com.google.cloud.contactcenterinsights.v1.ConversationName;
import com.google.cloud.contactcenterinsights.v1.GcsSource;
import com.google.cloud.contactcenterinsights.v1.LocationName;
import com.google.cloud.contactcenterinsights.v1.UploadConversationRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UploadConversation {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String conversationId = "example-conversation-id";
    String gcsAudioUri = "gs://example-bucket/example-audio.wav";
    uploadConversation(projectId, locationId, conversationId, gcsAudioUri);
  }

  public static void uploadConversation(
      String projectId, String locationId, String conversationId, String gcsAudioUri) {
    try (ContactCenterInsightsClient client =
        ContactCenterInsightsClient.create(
            ContactCenterInsightsSettings.newBuilder()
                .setEndpoint(
                    String.format("%s-contactcenterinsights.googleapis.com:443", locationId))
                .build())) {
      Conversation conversation =
          Conversation.newBuilder()
              .setMedium(Conversation.Medium.PHONE_CALL)
              .setDataSource(
                  ConversationDataSource.newBuilder()
                      .setGcsSource(GcsSource.newBuilder().setAudioUri(gcsAudioUri).build())
                      .build())
              .build();
      String parent = LocationName.of(projectId, locationId).toString();

      UploadConversationRequest.Builder requestBuilder =
          UploadConversationRequest.newBuilder()
              .setParent(parent)
              .setConversation(conversation);
      if (conversationId != null && !conversationId.isEmpty()) {
        requestBuilder.setConversationId(conversationId);
      }
      UploadConversationRequest request = requestBuilder.build();

      // Poll the long-running operation until conversation upload finishes
      Conversation response;
      try {
        response = client.uploadConversationAsync(request).get(10, TimeUnit.MINUTES);
      } catch (ExecutionException e) {
        // Some backend versions complete the operation successfully without packing a Conversation
        // object in the LRO response payload, causing GAX response unpacking to fail.
        if (e.getMessage() != null
            && e.getMessage().contains("succeeded, but encountered a problem unpacking it")
            && conversationId != null
            && !conversationId.isEmpty()) {
          String conversationName =
              ConversationName.of(projectId, locationId, conversationId).toString();
          response = client.getConversation(conversationName);
        } else {
          throw e;
        }
      }
      System.out.println("Uploaded conversation: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UploadConversation request failed for conversation "
              + conversationId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UploadConversation operation failed for conversation "
              + conversationId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println("Error: UploadConversation operation was interrupted: " + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: UploadConversation operation timed out for conversation "
              + conversationId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ContactCenterInsightsClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_upload_conversation]