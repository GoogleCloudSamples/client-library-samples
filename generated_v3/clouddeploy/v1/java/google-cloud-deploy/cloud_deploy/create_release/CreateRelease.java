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

package com.google.cloud.clouddeploy.v1;

// [START clouddeploy_v1_clouddeploy_release_create]
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.Release;
import java.util.concurrent.TimeUnit;

public class CreateRelease {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String projectId = "example-project-id";
    String releaseId = "example-release-id";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    String skaffoldConfigUri = "gs://example-bucket/source.tar.gz";
    createRelease(locationId, projectId, releaseId, deliveryPipelineId, skaffoldConfigUri);
  }

  public static void createRelease(
      String locationId,
      String projectId,
      String releaseId,
      String deliveryPipelineId,
      String skaffoldConfigUri)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/deliveryPipelines/%s",
              projectId, locationId, deliveryPipelineId);
      Release release =
          Release.newBuilder()
              .setDescription("Sample release created via Cloud Deploy API")
              .setSkaffoldConfigUri(skaffoldConfigUri)
              .build();

      // CreateRelease is a long-running operation; wait for it to complete.
      Release response =
          client.createReleaseAsync(parent, release, releaseId).get(5, TimeUnit.MINUTES);
      System.out.println("Release created: " + response.getName());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_release_create]