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

// [START infra-manager_v1_config_deploymentgroup_update]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.DeploymentGroup;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateDeploymentGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String deploymentGroupId = "example-deployment-group-id";
    String locationId = "example-location-id";
    updateDeploymentGroup(projectId, deploymentGroupId, locationId);
  }

  public static void updateDeploymentGroup(
      String projectId, String deploymentGroupId, String locationId) throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      String deploymentGroupName =
          String.format(
              "projects/%s/locations/%s/deploymentGroups/%s",
              projectId, locationId, deploymentGroupId);
      DeploymentGroup deploymentGroup =
          DeploymentGroup.newBuilder()
              .setName(deploymentGroupName)
              .putLabels("env", "staging")
              .build();

      DeploymentGroup response =
          client.updateDeploymentGroupAsync(deploymentGroup, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated deployment group: " + response.getName());
    }
  }
}
// [END infra-manager_v1_config_deploymentgroup_update]