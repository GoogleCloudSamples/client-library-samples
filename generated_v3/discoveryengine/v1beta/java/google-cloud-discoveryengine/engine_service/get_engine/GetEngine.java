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

// [START discoveryengine_v1beta_engineservice_engine_get]
import com.google.cloud.discoveryengine.v1beta.Engine;
import com.google.cloud.discoveryengine.v1beta.EngineName;
import com.google.cloud.discoveryengine.v1beta.EngineServiceClient;
import com.google.cloud.discoveryengine.v1beta.GetEngineRequest;

public class GetEngine {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String engineId = "example-engine-id";
    getEngine(projectId, locationId, collectionId, engineId);
  }

  /** Retrieves an existing Discovery Engine instance by resource name. */
  public static void getEngine(
      String projectId, String locationId, String collectionId, String engineId) throws Exception {
    try (EngineServiceClient client = EngineServiceClient.create()) {
      String name = EngineName.of(projectId, locationId, collectionId, engineId).toString();

      GetEngineRequest request = GetEngineRequest.newBuilder().setName(name).build();

      Engine response = client.getEngine(request);
      System.out.println("Engine name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Create time: " + response.getCreateTime());
      }
      System.out.println("Industry vertical: " + response.getIndustryVertical());
      System.out.println("Solution type: " + response.getSolutionType());
    }
  }
}
// [END discoveryengine_v1beta_engineservice_engine_get]