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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_sessionservice_files_list]
import com.google.cloud.discoveryengine.v1alpha.SessionServiceClient;

public class ListFiles {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String engineId = "example-engine_id";
    String sessionId = "example-session_id";
    listFiles(projectId, locationId, collectionId, engineId, sessionId);
  }

  /** Lists metadata for all files in a Discovery Engine session. */
  public static void listFiles(
      String projectId,
      String locationId,
      String collectionId,
      String engineId,
      String sessionId)
      throws Exception {
    // Initialize the SessionServiceClient using Application Default Credentials
    try (SessionServiceClient client = SessionServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/collections/%s/engines/%s/sessions/%s",
              projectId, locationId, collectionId, engineId, sessionId);

      int count = 0;
      for (var file : client.listFiles(parent).iterateAll()) {
        System.out.println("File: " + file.getName());
        count++;
      }
      System.out.println("Total files: " + count);
    }
  }
}
// [END discoveryengine_v1alpha_sessionservice_files_list]