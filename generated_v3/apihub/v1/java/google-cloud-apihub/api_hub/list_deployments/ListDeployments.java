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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihub_deployments_list]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Deployment;
import com.google.cloud.apihub.v1.LocationName;

public class ListDeployments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listDeployments(projectId, locationId);
  }

  /** Lists deployments in the specified project and location. */
  public static void listDeployments(String projectId, String locationId) throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      for (Deployment deployment : client.listDeployments(parent).iterateAll()) {
        System.out.println("Deployment name: " + deployment.getName());
        System.out.println("Display name: " + deployment.getDisplayName());
        if (deployment.hasCreateTime()) {
          System.out.println("Create time: " + deployment.getCreateTime().getSeconds());
        }
        System.out.println("Resource URI: " + deployment.getResourceUri());
      }
    }
  }
}
// [END apihub_v1_apihub_deployments_list]