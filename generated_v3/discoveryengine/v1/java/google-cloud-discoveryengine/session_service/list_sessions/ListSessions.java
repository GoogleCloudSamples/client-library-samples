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

// [START discoveryengine_v1_sessionservice_sessions_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.discoveryengine.v1.ListSessionsRequest;
import com.google.cloud.discoveryengine.v1.Session;
import com.google.cloud.discoveryengine.v1.SessionServiceClient;
import java.io.IOException;

public class ListSessions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    listSessions(projectId, locationId, dataStoreId);
  }

  public static void listSessions(String projectId, String locationId, String dataStoreId)
      throws Exception {
    try (SessionServiceClient client = SessionServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);
      ListSessionsRequest request =
          ListSessionsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Session session : client.listSessions(request).iterateAll()) {
        System.out.println("Session name: " + session.getName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListSessions request failed for data store %s in location %s and project %s: %s",
              dataStoreId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create SessionServiceClient: " + e.getMessage());
    }
  }
}
// [END discoveryengine_v1_sessionservice_sessions_list]