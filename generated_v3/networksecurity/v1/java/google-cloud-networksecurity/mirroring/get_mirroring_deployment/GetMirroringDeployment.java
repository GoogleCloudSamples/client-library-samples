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

// [START networksecurity_v1_mirroring_mirroringdeployment_get]
import com.google.cloud.networksecurity.v1.MirroringClient;
import com.google.cloud.networksecurity.v1.MirroringDeployment;
import com.google.cloud.networksecurity.v1.MirroringDeploymentName;
import java.io.IOException;

public class GetMirroringDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String mirroringDeploymentId = "example-mirroring_deployment_id";
    getMirroringDeployment(projectId, locationId, mirroringDeploymentId);
  }

  public static void getMirroringDeployment(
      String projectId, String locationId, String mirroringDeploymentId) throws Exception {
    // Initialize client that will be automatically closed after use.
    try (MirroringClient client = MirroringClient.create()) {
      String name =
          MirroringDeploymentName.of(projectId, locationId, mirroringDeploymentId).toString();
      MirroringDeployment response = client.getMirroringDeployment(name);
      System.out.println("Retrieved mirroring deployment: " + response.getName());
    }
  }
}
// [END networksecurity_v1_mirroring_mirroringdeployment_get]