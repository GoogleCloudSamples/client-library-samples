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

// [START infra-manager_v1_config_deploymentgrouprevisions_list]
package com.google.cloud.config.v1;

import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.DeploymentGroupRevision;
import java.io.IOException;

public class ListDeploymentGroupRevisions {

  public static void main(String[] args) throws IOException {
    String deploymentGroupId = "example-deployment-group-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listDeploymentGroupRevisions(deploymentGroupId, projectId, locationId);
  }

  public static void listDeploymentGroupRevisions(
      String deploymentGroupId, String projectId, String locationId) throws IOException {
    String parent =
        String.format(
            "projects/%s/locations/%s/deploymentGroups/%s",
            projectId, locationId, deploymentGroupId);

    try (ConfigClient client = ConfigClient.create()) {
      int count = 0;
      for (DeploymentGroupRevision revision :
          client.listDeploymentGroupRevisions(parent).iterateAll()) {
        System.out.println("Revision: " + revision.getName());
        count++;
      }
      System.out.println("Listed " + count + " deployment group revisions.");
    }
  }
}
// [END infra-manager_v1_config_deploymentgrouprevisions_list]