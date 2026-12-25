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

// [START discoveryengine_v1beta_conversationalsearchservice_sessions_list]
import com.google.cloud.discoveryengine.v1beta.ConversationalSearchServiceClient;
import com.google.cloud.discoveryengine.v1beta.ListSessionsRequest;
import com.google.cloud.discoveryengine.v1beta.Session;

public class ListSessions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    listSessions(projectId, locationId, dataStoreId);
  }

  public static void listSessions(String projectId, String locationId, String dataStoreId)
      throws Exception {
    try (ConversationalSearchServiceClient client = ConversationalSearchServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      ListSessionsRequest request = ListSessionsRequest.newBuilder().setParent(parent).build();

      for (Session session : client.listSessions(request).iterateAll()) {
        System.out.println("Session Name: " + session.getName());
        System.out.println("Session State: " + session.getState());
      }
    }
  }
}
// [END discoveryengine_v1beta_conversationalsearchservice_sessions_list]