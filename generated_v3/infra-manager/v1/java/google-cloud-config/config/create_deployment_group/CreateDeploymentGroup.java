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

package com.example;

// [START infra-manager_v1_config_deploymentgroup_create]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.DeploymentGroup;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateDeploymentGroup {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String deploymentGroupId = "example-deployment-group-id";
    String locationId = "us-central1";
    createDeploymentGroup(projectId, deploymentGroupId, locationId);
  }

  public static void createDeploymentGroup(
      String projectId, String deploymentGroupId, String locationId)
      throws IOException, ExecutionException, InterruptedException {
    try (ConfigClient client = ConfigClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      DeploymentGroup deploymentGroup =
          DeploymentGroup.newBuilder()
              .putLabels("env", "sample")
              .build();

      // Wait for the long-running operation to complete.
      DeploymentGroup response =
          client.createDeploymentGroupAsync(parent, deploymentGroup, deploymentGroupId).get();
      System.out.println("Created deployment group: " + response.getName());
    }
  }
}
// [END infra-manager_v1_config_deploymentgroup_create]