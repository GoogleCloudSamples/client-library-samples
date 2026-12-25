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

// [START infra-manager_v1_config_deploymentgroups_list]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.DeploymentGroup;
import java.io.IOException;

public class ListDeploymentGroups {

  public static void main(String[] args) throws IOException {
    String locationId = "us-central1";
    String projectId = "example-project-id";
    listDeploymentGroups(locationId, projectId);
  }

  public static void listDeploymentGroups(String locationId, String projectId) throws IOException {
    try (ConfigClient client = ConfigClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (DeploymentGroup deploymentGroup : client.listDeploymentGroups(parent).iterateAll()) {
        System.out.println("Found deployment group: " + deploymentGroup.getName());
      }
    }
  }
}
// [END infra-manager_v1_config_deploymentgroups_list]