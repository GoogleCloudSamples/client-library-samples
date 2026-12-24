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

// [START discoveryengine_v1_engineservice_engine_create]
import com.google.cloud.discoveryengine.v1.Engine;
import com.google.cloud.discoveryengine.v1.EngineServiceClient;
import com.google.cloud.discoveryengine.v1.SearchTier;
import com.google.cloud.discoveryengine.v1.SolutionType;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateEngine {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String engineId = "example-engine_id";
    createEngine(projectId, locationId, collectionId, engineId);
  }

  public static void createEngine(
      String projectId, String locationId, String collectionId, String engineId) throws Exception {
    try (EngineServiceClient client = EngineServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);

      Engine engine =
          Engine.newBuilder()
              .setDisplayName("Sample Search Engine")
              .setSolutionType(SolutionType.SOLUTION_TYPE_SEARCH)
              .setSearchEngineConfig(
                  Engine.SearchEngineConfig.newBuilder()
                      .setSearchTier(SearchTier.SEARCH_TIER_STANDARD)
                      .build())
              .addDataStoreIds("default_data_store")
              .build();

      // Initiate the long-running operation and wait for completion
      Engine createdEngine =
          client.createEngineAsync(parent, engine, engineId).get(5, TimeUnit.MINUTES);

      System.out.println("Created Engine: " + createdEngine.getName());
    }
  }
}
// [END discoveryengine_v1_engineservice_engine_create]