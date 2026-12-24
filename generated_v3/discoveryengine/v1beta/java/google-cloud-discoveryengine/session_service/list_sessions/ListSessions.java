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

// [START discoveryengine_v1beta_sessionservice_sessions_list]
import com.google.cloud.discoveryengine.v1beta.ListSessionsRequest;
import com.google.cloud.discoveryengine.v1beta.Session;
import com.google.cloud.discoveryengine.v1beta.SessionServiceClient;
import java.io.IOException;

public class ListSessions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    listSessions(projectId, locationId, dataStoreId);
  }

  public static void listSessions(String projectId, String locationId, String dataStoreId)
      throws Exception {
    // Initialize client that manages session service interactions
    try (SessionServiceClient client = SessionServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      ListSessionsRequest request = ListSessionsRequest.newBuilder().setParent(parent).build();

      // Retrieve and print sessions associated with the data store
      for (Session session : client.listSessions(request).iterateAll()) {
        System.out.printf("Session name: %s%n", session.getName());
        System.out.printf("User pseudo ID: %s%n", session.getUserPseudoId());
      }
    }
  }
}
// [END discoveryengine_v1beta_sessionservice_sessions_list]