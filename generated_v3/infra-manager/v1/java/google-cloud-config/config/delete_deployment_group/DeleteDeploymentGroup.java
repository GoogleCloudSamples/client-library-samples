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

// [START infra-manager_v1_config_deploymentgroup_delete]
package com.google.cloud.config.v1;

import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.DeploymentGroupName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteDeploymentGroup {

  public static void main(String[] args) throws Exception {
    String deploymentGroupId = "example-deployment-group-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    deleteDeploymentGroup(deploymentGroupId, projectId, locationId);
  }

  public static void deleteDeploymentGroup(
      String deploymentGroupId, String projectId, String locationId)
      throws IOException, ExecutionException, InterruptedException {
    try (ConfigClient client = ConfigClient.create()) {
      String name = DeploymentGroupName.of(projectId, locationId, deploymentGroupId).toString();

      // DeleteDeploymentGroup is a long-running operation; wait for it to complete.
      client.deleteDeploymentGroupAsync(name).get();
      System.out.println("Deleted deployment group: " + name);
    }
  }
}
// [END infra-manager_v1_config_deploymentgroup_delete]