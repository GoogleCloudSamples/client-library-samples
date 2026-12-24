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

package com.google.cloud.config;

// [START infra-manager_v1_config_deploymentgroup_get]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.DeploymentGroup;
import java.io.IOException;

public class GetDeploymentGroup {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String projectId = "example-project-id";
    String deploymentGroupId = "example-deployment-group-id";
    getDeploymentGroup(locationId, projectId, deploymentGroupId);
  }

  public static void getDeploymentGroup(
      String locationId, String projectId, String deploymentGroupId) throws IOException {
    try (ConfigClient client = ConfigClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/deploymentGroups/%s",
              projectId, locationId, deploymentGroupId);

      DeploymentGroup deploymentGroup = client.getDeploymentGroup(name);

      System.out.println("Deployment group name: " + deploymentGroup.getName());
    }
  }
}
// [END infra-manager_v1_config_deploymentgroup_get]