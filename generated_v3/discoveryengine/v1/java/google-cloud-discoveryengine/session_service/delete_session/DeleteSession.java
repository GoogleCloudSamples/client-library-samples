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

// [START discoveryengine_v1_sessionservice_session_delete]
import com.google.cloud.discoveryengine.v1.DeleteSessionRequest;
import com.google.cloud.discoveryengine.v1.SessionName;
import com.google.cloud.discoveryengine.v1.SessionServiceClient;
import java.io.IOException;

public class DeleteSession {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String sessionId = "example-session_id";
    deleteSession(projectId, locationId, dataStoreId, sessionId);
  }

  public static void deleteSession(
      String projectId, String locationId, String dataStoreId, String sessionId)
      throws Exception {
    try (SessionServiceClient client = SessionServiceClient.create()) {
      String name =
          SessionName.ofProjectLocationDataStoreSessionName(
                  projectId, locationId, dataStoreId, sessionId)
              .toString();

      DeleteSessionRequest request = DeleteSessionRequest.newBuilder().setName(name).build();

      client.deleteSession(request);
      System.out.println("Deleted session: " + name);
    }
  }
}
// [END discoveryengine_v1_sessionservice_session_delete]