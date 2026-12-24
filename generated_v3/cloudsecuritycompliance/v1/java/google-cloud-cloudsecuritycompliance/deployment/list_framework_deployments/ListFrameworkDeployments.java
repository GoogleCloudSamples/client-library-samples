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

package com.google.cloud.cloudsecuritycompliance.v1;

// [START cloudsecuritycompliance_v1_deployment_frameworkdeployments_list]
import com.google.cloud.cloudsecuritycompliance.v1.DeploymentClient;
import com.google.cloud.cloudsecuritycompliance.v1.FrameworkDeployment;

public class ListFrameworkDeployments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listFrameworkDeployments(projectId, locationId);
  }

  /** Lists framework deployments in a Google Cloud project and location. */
  public static void listFrameworkDeployments(String projectId, String locationId)
      throws Exception {
    try (DeploymentClient client = DeploymentClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      int count = 0;
      for (FrameworkDeployment deployment : client.listFrameworkDeployments(parent).iterateAll()) {
        System.out.println("Framework deployment: " + deployment.getName());
        count++;
      }
      System.out.println("Total framework deployments: " + count);
    }
  }
}
// [END cloudsecuritycompliance_v1_deployment_frameworkdeployments_list]