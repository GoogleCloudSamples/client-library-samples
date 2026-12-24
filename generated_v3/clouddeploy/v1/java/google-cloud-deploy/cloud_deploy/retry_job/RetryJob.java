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

// [START clouddeploy_v1_clouddeploy_retry_job]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.RetryJobRequest;
import com.google.cloud.deploy.v1.RetryJobResponse;
import java.io.IOException;

public class RetryJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    String releaseId = "example-release-id";
    String rolloutId = "example-rollout-id";
    String phaseId = "example-phase-id";
    String jobId = "example-job-id";
    retryJob(projectId, locationId, deliveryPipelineId, releaseId, rolloutId, phaseId, jobId);
  }

  public static void retryJob(
      String projectId,
      String locationId,
      String deliveryPipelineId,
      String releaseId,
      String rolloutId,
      String phaseId,
      String jobId)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String rollout =
          String.format(
              "projects/%s/locations/%s/deliveryPipelines/%s/releases/%s/rollouts/%s",
              projectId, locationId, deliveryPipelineId, releaseId, rolloutId);

      RetryJobRequest request =
          RetryJobRequest.newBuilder()
              .setRollout(rollout)
              .setPhaseId(phaseId)
              .setJobId(jobId)
              .build();

      RetryJobResponse response = client.retryJob(request);
      System.out.println("RetryJob initiated successfully for job: " + jobId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: RetryJob request failed for job %s in phase %s of rollout %s in project %s and location %s: %s",
              jobId, phaseId, rolloutId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END clouddeploy_v1_clouddeploy_retry_job]