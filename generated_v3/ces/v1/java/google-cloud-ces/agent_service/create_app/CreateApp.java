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

package com.google.cloud.ces.v1;

// [START ces_v1_agentservice_app_create]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.App;
import com.google.cloud.ces.v1.CreateAppRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateApp {

  public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    createApp(projectId, locationId, appId);
  }

  public static void createApp(String projectId, String locationId, String appId)
      throws IOException, ExecutionException, InterruptedException {
    // Initialize client with Application Default Credentials using HTTP/JSON transport
    try (AgentServiceClient client =
        AgentServiceClient.create(AgentServiceSettings.newHttpJsonBuilder().build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      App app = App.newBuilder().setDisplayName("Sample CES App").build();

      CreateAppRequest request =
          CreateAppRequest.newBuilder()
              .setParent(parent)
              .setAppId(appId)
              .setApp(app)
              .build();

      // Wait for the long-running operation to complete
      App response = client.createAppAsync(request).get();
      System.out.println("Created app: " + response.getName());
    }
  }
}
// [END ces_v1_agentservice_app_create]