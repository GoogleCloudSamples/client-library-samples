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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihub_deployment_update]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Deployment;
import com.google.cloud.apihub.v1.DeploymentName;
import com.google.protobuf.FieldMask;

public class UpdateDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String deploymentId = "example-deployment_id";
    updateDeployment(projectId, locationId, deploymentId);
  }

  public static void updateDeployment(String projectId, String locationId, String deploymentId)
      throws Exception {
    // Initialize client that will be used to send requests.
    try (ApiHubClient client = ApiHubClient.create()) {
      Deployment deployment =
          Deployment.newBuilder()
              .setName(DeploymentName.of(projectId, locationId, deploymentId).toString())
              .setDescription("Updated deployment description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Deployment response = client.updateDeployment(deployment, updateMask);
      System.out.println("Updated deployment: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END apihub_v1_apihub_deployment_update]