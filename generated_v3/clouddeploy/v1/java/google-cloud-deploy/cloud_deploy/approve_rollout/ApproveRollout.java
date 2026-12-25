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

// [START clouddeploy_v1_clouddeploy_approve_rollout]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.ApproveRolloutRequest;
import com.google.cloud.deploy.v1.ApproveRolloutResponse;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.RolloutName;
import java.io.IOException;

public class ApproveRollout {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String deliveryPipelineId = "example-delivery_pipeline_id";
    String releaseId = "example-release_id";
    String rolloutId = "example-rollout_id";
    approveRollout(projectId, locationId, deliveryPipelineId, releaseId, rolloutId);
  }

  public static void approveRollout(
      String projectId,
      String locationId,
      String deliveryPipelineId,
      String releaseId,
      String rolloutId)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      boolean approved = true;
      String name =
          RolloutName.of(projectId, locationId, deliveryPipelineId, releaseId, rolloutId).toString();

      ApproveRolloutRequest request =
          ApproveRolloutRequest.newBuilder().setName(name).setApproved(approved).build();

      ApproveRolloutResponse response = client.approveRollout(request);
      System.out.println("Rollout approved: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the rollout exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ApproveRollout request failed for rollout "
              + rolloutId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_approve_rollout]