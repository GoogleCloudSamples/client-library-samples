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

// [START ces_v1_agentservice_deployments_list]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.AgentServiceSettings;
import com.google.cloud.ces.v1.Deployment;
import java.io.IOException;

public class ListDeployments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    listDeployments(projectId, locationId, appId);
  }

  /** Lists deployments for a CES app. */
  public static void listDeployments(String projectId, String locationId, String appId)
      throws IOException {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      for (Deployment deployment : client.listDeployments(parent).iterateAll()) {
        System.out.println("Resource ID: " + deployment.getName());
        System.out.println("Display Name: " + deployment.getDisplayName());
        if (deployment.hasCreateTime()) {
          System.out.println("Creation Date: " + deployment.getCreateTime().getSeconds());
        }
        System.out.println("App Version: " + deployment.getAppVersion());
        System.out.println("Channel Type: " + deployment.getChannelProfile().getChannelType());
        System.out.println("Etag: " + deployment.getEtag());
      }
    }
  }
}
// [END ces_v1_agentservice_deployments_list]