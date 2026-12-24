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

// [START apihub_v1_apihub_deployment_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Deployment;
import com.google.cloud.apihub.v1.DeploymentName;

public class GetDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String deploymentId = "example-deployment_id";
    getDeployment(projectId, locationId, deploymentId);
  }

  public static void getDeployment(String projectId, String locationId, String deploymentId)
      throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      String name = DeploymentName.of(projectId, locationId, deploymentId).toString();
      Deployment response = client.getDeployment(name);
      System.out.println("Deployment name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetDeployment request failed for deployment "
              + deploymentId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END apihub_v1_apihub_deployment_get]