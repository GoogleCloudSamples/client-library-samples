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

// [START ces_v1_agentservice_deployment_get]
import com.google.cloud.ces.v1.AgentServiceClient;
import com.google.cloud.ces.v1.Deployment;
import com.google.cloud.ces.v1.DeploymentName;
import com.google.cloud.ces.v1.GetDeploymentRequest;

public class GetDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String deploymentId = "example-deployment-id";
    getDeployment(projectId, locationId, appId, deploymentId);
  }

  public static void getDeployment(
      String projectId, String locationId, String appId, String deploymentId) throws Exception {
    // Initialize client that will be automatically closed after use.
    try (AgentServiceClient client = AgentServiceClient.create()) {
      String name =
          DeploymentName.of(projectId, locationId, appId, deploymentId).toString();

      GetDeploymentRequest request = GetDeploymentRequest.newBuilder().setName(name).build();

      Deployment response = client.getDeployment(request);
      System.out.println("Retrieved deployment: " + response.getName());
    }
  }
}
// [END ces_v1_agentservice_deployment_get]