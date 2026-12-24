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

// [START clouddeploy_v1_clouddeploy_rollout_get]
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.Rollout;
import com.google.cloud.deploy.v1.RolloutName;
import java.io.IOException;

public class GetRollout {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    String releaseId = "example-release-id";
    String locationId = "example-location-id";
    String rolloutId = "example-rollout-id";
    getRollout(projectId, deliveryPipelineId, releaseId, locationId, rolloutId);
  }

  public static void getRollout(
      String projectId,
      String deliveryPipelineId,
      String releaseId,
      String locationId,
      String rolloutId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String name =
          RolloutName.of(projectId, locationId, deliveryPipelineId, releaseId, rolloutId)
              .toString();

      Rollout rollout = client.getRollout(name);

      System.out.println("Rollout name: " + rollout.getName());
      System.out.println("Rollout state: " + rollout.getState());
      System.out.println("Rollout target ID: " + rollout.getTargetId());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_rollout_get]