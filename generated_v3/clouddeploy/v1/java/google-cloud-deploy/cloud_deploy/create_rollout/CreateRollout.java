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

// [START clouddeploy_v1_clouddeploy_rollout_create]
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.Rollout;
import java.util.concurrent.TimeUnit;

public class CreateRollout {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String rolloutId = "example-rollout_id";
    String deliveryPipelineId = "example-delivery_pipeline_id";
    String releaseId = "example-release_id";
    String locationId = "example-location_id";
    createRollout(projectId, rolloutId, deliveryPipelineId, releaseId, locationId);
  }

  public static void createRollout(
      String projectId,
      String rolloutId,
      String deliveryPipelineId,
      String releaseId,
      String locationId)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/deliveryPipelines/%s/releases/%s",
              projectId, locationId, deliveryPipelineId, releaseId);
      Rollout rollout =
          Rollout.newBuilder()
              .setTargetId("prod-target")
              .setDescription("Production rollout")
              .build();

      Rollout response =
          client.createRolloutAsync(parent, rollout, rolloutId).get(5, TimeUnit.MINUTES);
      System.out.println("Rollout created: " + response.getName());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_rollout_create]