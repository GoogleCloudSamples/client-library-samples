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

package com.google.cloud.deploy.v1;

// [START clouddeploy_v1_clouddeploy_release_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.Release;
import com.google.cloud.deploy.v1.ReleaseName;

public class GetRelease {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String releaseId = "example-release_id";
    String deliveryPipelineId = "example-delivery_pipeline_id";
    String locationId = "example-location_id";
    getRelease(projectId, releaseId, deliveryPipelineId, locationId);
  }

  public static void getRelease(
      String projectId, String releaseId, String deliveryPipelineId, String locationId)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String name =
          ReleaseName.of(projectId, locationId, deliveryPipelineId, releaseId).toString();

      Release release = client.getRelease(name);

      System.out.println("Release name: " + release.getName());
      System.out.println("Release render state: " + release.getRenderState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetRelease request failed for release "
              + releaseId
              + " in delivery pipeline "
              + deliveryPipelineId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_release_get]