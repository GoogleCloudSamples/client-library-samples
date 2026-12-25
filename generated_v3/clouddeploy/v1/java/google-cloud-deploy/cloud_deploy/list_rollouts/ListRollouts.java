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

// [START clouddeploy_v1_clouddeploy_rollouts_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.ReleaseName;
import com.google.cloud.deploy.v1.Rollout;
import java.io.IOException;

public class ListRollouts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    String releaseId = "example-release-id";
    listRollouts(projectId, locationId, deliveryPipelineId, releaseId);
  }

  public static void listRollouts(
      String projectId, String locationId, String deliveryPipelineId, String releaseId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String parent =
          ReleaseName.of(projectId, locationId, deliveryPipelineId, releaseId).toString();

      for (Rollout rollout : client.listRollouts(parent).iterateAll()) {
        System.out.println("Rollout: " + rollout.getName() + " (State: " + rollout.getState() + ")");
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListRollouts request failed for release "
              + releaseId
              + " in delivery pipeline "
              + deliveryPipelineId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_rollouts_list]