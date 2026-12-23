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

// [START discoveryengine_v1beta_engineservice_engine_update]
import com.google.cloud.discoveryengine.v1beta.Engine;
import com.google.cloud.discoveryengine.v1beta.EngineName;
import com.google.cloud.discoveryengine.v1beta.EngineServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateEngine {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String engineId = "example-engine-id";
    updateEngine(projectId, locationId, collectionId, engineId);
  }

  public static void updateEngine(
      String projectId, String locationId, String collectionId, String engineId)
      throws IOException {
    try (EngineServiceClient client = EngineServiceClient.create()) {
      Engine engine =
          Engine.newBuilder()
              .setName(
                  EngineName.of(projectId, locationId, collectionId, engineId).toString())
              .setDisplayName("Updated Sample Engine")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Engine updatedEngine = client.updateEngine(engine, updateMask);
      System.out.println("Updated Engine Name: " + updatedEngine.getName());
      System.out.println("Updated Display Name: " + updatedEngine.getDisplayName());
    }
  }
}
// [END discoveryengine_v1beta_engineservice_engine_update]