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

// [START clouddeploy_v1_clouddeploy_releases_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.Release;

public class ListReleases {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    listReleases(projectId, locationId, deliveryPipelineId);
  }

  public static void listReleases(String projectId, String locationId, String deliveryPipelineId)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/deliveryPipelines/%s",
              projectId, locationId, deliveryPipelineId);

      for (Release release : client.listReleases(parent).iterateAll()) {
        System.out.println("Release: " + release.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListReleases request failed for delivery pipeline "
              + deliveryPipelineId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_releases_list]