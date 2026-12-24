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

// [START discoveryengine_v1beta_sessionservice_session_update]
import com.google.cloud.discoveryengine.v1beta.Session;
import com.google.cloud.discoveryengine.v1beta.SessionServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateSession {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String sessionId = "example-session_id";
    updateSession(projectId, locationId, dataStoreId, sessionId);
  }

  /** Updates the display name of an existing Discovery Engine session. */
  public static void updateSession(
      String projectId, String locationId, String dataStoreId, String sessionId) throws Exception {
    try (SessionServiceClient client = SessionServiceClient.create()) {
      Session session =
          Session.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/dataStores/%s/sessions/%s",
                      projectId, locationId, dataStoreId, sessionId))
              .setDisplayName("Updated Session Display Name")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Session response = client.updateSession(session, updateMask);

      System.out.println("Updated Session: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
    }
  }
}
// [END discoveryengine_v1beta_sessionservice_session_update]