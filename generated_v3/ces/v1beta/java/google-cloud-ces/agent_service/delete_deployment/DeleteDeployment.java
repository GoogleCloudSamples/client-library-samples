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

// [START ces_v1beta_agentservice_deployment_delete]
import com.google.cloud.ces.v1beta.AgentServiceClient;
import com.google.cloud.ces.v1beta.AgentServiceSettings;
import java.io.IOException;

public class DeleteDeployment {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us";
    String appId = "example-app-id";
    String deploymentId = "example-deployment-id";
    deleteDeployment(projectId, locationId, appId, deploymentId);
  }

  /** Deletes a Customer Engagement Suite (CES) deployment. */
  public static void deleteDeployment(
      String projectId, String locationId, String appId, String deploymentId) throws IOException {
    AgentServiceSettings settings = AgentServiceSettings.newHttpJsonBuilder().build();
    try (AgentServiceClient client = AgentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/deployments/%s",
              projectId, locationId, appId, deploymentId);

      client.deleteDeployment(name);
      System.out.println("Deleted deployment: " + name);
    }
  }
}
// [END ces_v1beta_agentservice_deployment_delete]