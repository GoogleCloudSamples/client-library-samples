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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_mirroring_mirroringdeploymentgroup_get]
import com.google.cloud.networksecurity.v1.MirroringClient;
import com.google.cloud.networksecurity.v1.MirroringDeploymentGroup;

public class GetMirroringDeploymentGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Mirroring deployment groups are global resources.
    String locationId = "global";
    String mirroringDeploymentGroupId = "example-mirroring-deployment-group-id";
    getMirroringDeploymentGroup(projectId, locationId, mirroringDeploymentGroupId);
  }

  public static void getMirroringDeploymentGroup(
      String projectId, String locationId, String mirroringDeploymentGroupId) throws Exception {
    try (MirroringClient client = MirroringClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/mirroringDeploymentGroups/%s",
              projectId, locationId, mirroringDeploymentGroupId);

      MirroringDeploymentGroup response = client.getMirroringDeploymentGroup(name);
      System.out.println("Retrieved mirroring deployment group: " + response.getName());
    }
  }
}
// [END networksecurity_v1_mirroring_mirroringdeploymentgroup_get]