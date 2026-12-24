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

// [START discoveryengine_v1_engineservice_engine_update]
import com.google.cloud.discoveryengine.v1.Engine;
import com.google.cloud.discoveryengine.v1.EngineName;
import com.google.cloud.discoveryengine.v1.EngineServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateEngine {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    String engineId = "example-engine_id";
    updateEngine(projectId, locationId, collectionId, engineId);
  }

  public static void updateEngine(
      String projectId, String locationId, String collectionId, String engineId)
      throws Exception {
    try (EngineServiceClient client = EngineServiceClient.create()) {
      Engine engine =
          Engine.newBuilder()
              .setName(EngineName.of(projectId, locationId, collectionId, engineId).toString())
              .setDisplayName("Updated Engine Display Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Engine response = client.updateEngine(engine, updateMask);

      System.out.println("Updated engine: " + response.getName());
      System.out.println("Updated display name: " + response.getDisplayName());
    }
  }
}
// [END discoveryengine_v1_engineservice_engine_update]