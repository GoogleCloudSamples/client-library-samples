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

// [START infra-manager_v1_config_deprovision_deployment_group]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.ConfigSettings;
import com.google.cloud.config.v1.DeploymentGroup;
import com.google.cloud.config.v1.DeprovisionDeploymentGroupRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeprovisionDeploymentGroup {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String projectId = "example-project-id";
    String deploymentGroupId = "example-deployment-group-id";
    deprovisionDeploymentGroup(locationId, projectId, deploymentGroupId);
  }

  public static void deprovisionDeploymentGroup(
      String locationId, String projectId, String deploymentGroupId)
      throws IOException, ExecutionException, InterruptedException {
    try (ConfigClient client = ConfigClient.create(ConfigSettings.newHttpJsonBuilder().build())) {
      String name =
          String.format(
              "projects/%s/locations/%s/deploymentGroups/%s",
              projectId, locationId, deploymentGroupId);

      DeprovisionDeploymentGroupRequest request =
          DeprovisionDeploymentGroupRequest.newBuilder().setName(name).build();

      // DeprovisionDeploymentGroup is a long-running operation; wait for it to complete.
      DeploymentGroup response = client.deprovisionDeploymentGroupAsync(request).get();
      System.out.println("Deprovisioned deployment group: " + response.getName());
    }
  }
}
// [END infra-manager_v1_config_deprovision_deployment_group]