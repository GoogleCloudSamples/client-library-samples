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

// [START clouddeploy_v1_clouddeploy_ignore_job]
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.IgnoreJobRequest;
import com.google.cloud.deploy.v1.IgnoreJobResponse;
import java.io.IOException;

public class IgnoreJob {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    String releaseId = "example-release-id";
    String rolloutId = "example-rollout-id";
    String phaseId = "example-phase-id";
    String jobId = "example-job-id";
    ignoreJob(projectId, locationId, deliveryPipelineId, releaseId, rolloutId, phaseId, jobId);
  }

  /** Ignores a failed or halted job in a Cloud Deploy rollout. */
  public static void ignoreJob(
      String projectId,
      String locationId,
      String deliveryPipelineId,
      String releaseId,
      String rolloutId,
      String phaseId,
      String jobId)
      throws IOException {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String rollout =
          "projects/"
              + projectId
              + "/locations/"
              + locationId
              + "/deliveryPipelines/"
              + deliveryPipelineId
              + "/releases/"
              + releaseId
              + "/rollouts/"
              + rolloutId;

      IgnoreJobRequest request =
          IgnoreJobRequest.newBuilder()
              .setRollout(rollout)
              .setPhaseId(phaseId)
              .setJobId(jobId)
              .build();

      IgnoreJobResponse response = client.ignoreJob(request);
      System.out.println("Ignored job: " + jobId + " for rollout: " + rollout);
    }
  }
}
// [END clouddeploy_v1_clouddeploy_ignore_job]