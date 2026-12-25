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

package com.google.cloud.ces.v1beta;

// [START ces_v1beta_agentservice_apps_list]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.App;
import com.google.cloud.ces.v1beta.ListAppsRequest;
import java.io.IOException;

public class ListApps {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listApps(projectId, locationId);
  }

  public static void listApps(String projectId, String locationId) throws IOException {
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      ListAppsRequest request = ListAppsRequest.newBuilder().setParent(parent).build();

      for (App app : client.listApps(request).iterateAll()) {
        System.out.println("App name: " + app.getName());
        System.out.println("Display name: " + app.getDisplayName());
      }
    }
  }
}
// [END ces_v1beta_agentservice_apps_list]