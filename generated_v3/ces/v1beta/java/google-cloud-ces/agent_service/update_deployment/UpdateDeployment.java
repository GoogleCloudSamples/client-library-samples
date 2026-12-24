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

// [START ces_v1beta_agentservice_deployment_update]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.Deployment;
import com.google.cloud.ces.v1beta.DeploymentName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String deploymentId = "example-deployment_id";
    updateDeployment(projectId, locationId, appId, deploymentId);
  }

  public static void updateDeployment(
      String projectId, String locationId, String appId, String deploymentId) throws Exception {
    try (AgentServiceClient client = AgentServiceClient.create()) {
      Deployment deployment =
          Deployment.newBuilder()
              .setName(DeploymentName.of(projectId, locationId, appId, deploymentId).toString())
              .setDisplayName("Updated Deployment Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Deployment response = client.updateDeployment(deployment, updateMask);
      System.out.println("Updated deployment: " + response.getName());
    }
  }
}
// [END ces_v1beta_agentservice_deployment_update]