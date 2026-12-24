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

package com.google.cloud.config.v1;

// [START infra-manager_v1_config_deployment_update]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.Deployment;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String deploymentId = "example-deployment_id";
    updateDeployment(projectId, locationId, deploymentId);
  }

  public static void updateDeployment(String projectId, String locationId, String deploymentId)
      throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      String deploymentPath =
          String.format("projects/%s/locations/%s/deployments/%s", projectId, locationId, deploymentId);

      // Construct deployment with modified labels
      Deployment deployment =
          Deployment.newBuilder()
              .setName(deploymentPath)
              .putLabels("status", "updated")
              .build();

      // Specify which fields to apply during the update operation
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      // Block until the long-running deployment update completes
      Deployment response = client.updateDeploymentAsync(deployment, updateMask).get();
      System.out.println("Updated deployment: " + response.getName());
    }
  }
}
// [END infra-manager_v1_config_deployment_update]