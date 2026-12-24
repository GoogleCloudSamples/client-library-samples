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

// [START discoveryengine_v1beta_sessionservice_session_create]
import com.google.cloud.discoveryengine.v1beta.Session;
import com.google.cloud.discoveryengine.v1beta.SessionServiceClient;

public class CreateSession {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String sessionId = "example-session_id";
    createSession(projectId, locationId, dataStoreId, sessionId);
  }

  /** Creates a Discovery Engine session in the specified data store. */
  public static void createSession(
      String projectId, String locationId, String dataStoreId, String sessionId) throws Exception {
    try (SessionServiceClient client = SessionServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      Session.Builder sessionBuilder = Session.newBuilder();
      if (sessionId != null && !sessionId.isEmpty()) {
        sessionBuilder.setName(String.format("%s/sessions/%s", parent, sessionId));
      }
      sessionBuilder.setUserPseudoId("example-user-pseudo-id");
      Session session = sessionBuilder.build();

      Session response = client.createSession(parent, session);
      System.out.println("Created session: " + response.getName());
      System.out.println("Session state: " + response.getState());
      System.out.println("User pseudo ID: " + response.getUserPseudoId());
    }
  }
}
// [END discoveryengine_v1beta_sessionservice_session_create]