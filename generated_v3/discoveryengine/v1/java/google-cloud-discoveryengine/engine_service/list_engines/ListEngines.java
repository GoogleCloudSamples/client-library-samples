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

// [START discoveryengine_v1_engineservice_engines_list]
import com.google.cloud.discoveryengine.v1.CollectionName;
import com.google.cloud.discoveryengine.v1.Engine;
import com.google.cloud.discoveryengine.v1.EngineServiceClient;
import com.google.cloud.discoveryengine.v1.ListEnginesRequest;

public class ListEngines {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    listEngines(projectId, locationId, collectionId);
  }

  public static void listEngines(String projectId, String locationId, String collectionId)
      throws Exception {
    // Initializes client that will be closed when the try block exits.
    try (EngineServiceClient client = EngineServiceClient.create()) {
      String parent = CollectionName.of(projectId, locationId, collectionId).toString();
      ListEnginesRequest request = ListEnginesRequest.newBuilder()
          .setParent(parent)
          .build();

      for (Engine engine : client.listEngines(request).iterateAll()) {
        System.out.println("Engine name: " + engine.getName());
        System.out.println("Display name: " + engine.getDisplayName());
      }
    }
  }
}
// [END discoveryengine_v1_engineservice_engines_list]