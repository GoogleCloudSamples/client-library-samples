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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_sessionservice_session_create]
import com.google.cloud.discoveryengine.v1.Session;
import com.google.cloud.discoveryengine.v1.SessionServiceClient;
import java.io.IOException;

public class CreateSession {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    createSession(projectId, locationId, dataStoreId);
  }

  public static void createSession(String projectId, String locationId, String dataStoreId)
      throws IOException {
    try (SessionServiceClient client = SessionServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);
      Session session = Session.newBuilder().setState(Session.State.IN_PROGRESS).build();

      Session response = client.createSession(parent, session);
      System.out.println("Created session: " + response.getName());
    }
  }
}
// [END discoveryengine_v1_sessionservice_session_create]