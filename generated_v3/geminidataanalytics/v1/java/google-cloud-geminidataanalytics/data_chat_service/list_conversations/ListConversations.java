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

// [START geminidataanalytics_v1_datachatservice_conversations_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.geminidataanalytics.v1.Conversation;
import com.google.cloud.geminidataanalytics.v1.DataChatServiceClient;
import java.io.IOException;

public class ListConversations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listConversations(projectId, locationId);
  }

  public static void listConversations(String projectId, String locationId) throws Exception {
    try (DataChatServiceClient client = DataChatServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (Conversation conversation : client.listConversations(parent).iterateAll()) {
        System.out.println("Conversation: " + conversation.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListConversations request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create client: " + e.getMessage());
    }
  }
}
// [END geminidataanalytics_v1_datachatservice_conversations_list]