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

// [START ces_v1beta_agentservice_app_update]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import com.google.cloud.ces.v1beta.App;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateApp {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    updateApp(projectId, locationId, appId);
  }

  public static void updateApp(String projectId, String locationId, String appId) throws Exception {
    try (AgentServiceClient client =
        AgentServiceClient.create(AgentServiceSettings.newHttpJsonBuilder().build())) {
      App app =
          App.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/apps/%s", projectId, locationId, appId))
              .setDescription("Updated description for the application")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      App response = client.updateApp(app, updateMask);
      System.out.println("Updated application name: " + response.getName());
      System.out.println("Updated description: " + response.getDescription());
    }
  }
}
// [END ces_v1beta_agentservice_app_update]