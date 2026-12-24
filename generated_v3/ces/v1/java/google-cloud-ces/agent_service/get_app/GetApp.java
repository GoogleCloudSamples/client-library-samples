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

// [START ces_v1_agentservice_app_get]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.App;
import com.google.cloud.ces.v1.AppName;
import java.io.IOException;

public class GetApp {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    getApp(projectId, locationId, appId);
  }

  public static void getApp(String projectId, String locationId, String appId) throws Exception {
    // Initialize the client using Application Default Credentials (ADC).
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String name = AppName.of(projectId, locationId, appId).toString();

      App response = client.getApp(name);
      System.out.println("Retrieved app: " + response.getName());
    }
  }
}
// [END ces_v1_agentservice_app_get]