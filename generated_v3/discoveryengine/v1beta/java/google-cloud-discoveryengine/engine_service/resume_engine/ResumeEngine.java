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

// [START discoveryengine_v1beta_engineservice_resume_engine]
import com.google.cloud.discoveryengine.v1beta.Engine;
import com.google.cloud.discoveryengine.v1beta.EngineName;
import com.google.cloud.discoveryengine.v1beta.EngineServiceClient;
import com.google.cloud.discoveryengine.v1beta.ResumeEngineRequest;
import java.io.IOException;

public class ResumeEngine {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String collectionId = "default_collection";
    String engineId = "example-engine-id";
    resumeEngine(projectId, locationId, collectionId, engineId);
  }

  public static void resumeEngine(
      String projectId, String locationId, String collectionId, String engineId) throws Exception {
    // Initialize the client in a try-with-resources statement to safely close network resources.
    try (EngineServiceClient client = EngineServiceClient.create()) {
      String name = EngineName.of(projectId, locationId, collectionId, engineId).toString();

      ResumeEngineRequest request = ResumeEngineRequest.newBuilder().setName(name).build();

      Engine response = client.resumeEngine(request);
      System.out.println("Resumed engine: " + response.getName());
    }
  }
}
// [END discoveryengine_v1beta_engineservice_resume_engine]