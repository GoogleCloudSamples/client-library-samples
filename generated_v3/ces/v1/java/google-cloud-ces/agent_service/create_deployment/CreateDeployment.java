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

// [START ces_v1_agentservice_deployment_create]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.ChannelProfile;
import com.google.cloud.ces.v1.Deployment;

public class CreateDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String deploymentId = "example-deployment-id";
    createDeployment(projectId, locationId, appId, deploymentId);
  }

  /** Creates a deployment for a CES app with a web UI channel profile. */
  public static void createDeployment(
      String projectId, String locationId, String appId, String deploymentId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);
      Deployment deployment =
          Deployment.newBuilder()
              .setDisplayName("Sample Deployment")
              .setChannelProfile(
                  ChannelProfile.newBuilder()
                      .setChannelType(ChannelProfile.ChannelType.WEB_UI)
                      .build())
              .build();

      Deployment response = client.createDeployment(parent, deployment, deploymentId);
      System.out.println("Created deployment: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Channel type: " + response.getChannelProfile().getChannelType());
    }
  }
}
// [END ces_v1_agentservice_deployment_create]