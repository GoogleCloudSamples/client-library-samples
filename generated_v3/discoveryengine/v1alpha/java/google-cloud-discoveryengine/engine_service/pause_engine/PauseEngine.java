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

// [START discoveryengine_v1alpha_engineservice_pause_engine]
import com.google.cloud.discoveryengine.v1alpha.Engine;
import com.google.cloud.discoveryengine.v1alpha.EngineName;
import com.google.cloud.discoveryengine.v1alpha.EngineServiceClient;
import com.google.cloud.discoveryengine.v1alpha.PauseEngineRequest;
import java.io.IOException;

public class PauseEngine {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String engineId = "example-engine_id";
    String projectId = "example-project_id";
    pauseEngine(locationId, collectionId, engineId, projectId);
  }

  public static void pauseEngine(
      String locationId, String collectionId, String engineId, String projectId)
      throws Exception {
    try (EngineServiceClient client = EngineServiceClient.create()) {
      String name = EngineName.of(projectId, locationId, collectionId, engineId).toString();

      PauseEngineRequest request = PauseEngineRequest.newBuilder().setName(name).build();

      Engine response = client.pauseEngine(request);
      System.out.println("Paused engine: " + response.getName());
    }
  }
}
// [END discoveryengine_v1alpha_engineservice_pause_engine]