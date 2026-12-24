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

// [START clouddeploy_v1_clouddeploy_jobrun_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.JobRun;
import com.google.cloud.deploy.v1.JobRunName;
import java.io.IOException;

public class GetJobRun {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    String releaseId = "example-release-id";
    String rolloutId = "example-rollout-id";
    String jobRunId = "example-job-run-id";
    if (args.length >= 6) {
      projectId = args[0];
      locationId = args[1];
      deliveryPipelineId = args[2];
      releaseId = args[3];
      rolloutId = args[4];
      jobRunId = args[5];
    }
    getJobRun(projectId, locationId, deliveryPipelineId, releaseId, rolloutId, jobRunId);
  }

  public static void getJobRun(
      String projectId,
      String locationId,
      String deliveryPipelineId,
      String releaseId,
      String rolloutId,
      String jobRunId) {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String name =
          JobRunName.of(
                  projectId,
                  locationId,
                  deliveryPipelineId,
                  releaseId,
                  rolloutId,
                  jobRunId)
              .toString();

      JobRun response = client.getJobRun(name);
      System.out.println("Job Run Name: " + response.getName());
      System.out.println("Job Run Phase ID: " + response.getPhaseId());
      System.out.println("Job Run Job ID: " + response.getJobId());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetJobRun request failed for job run "
              + jobRunId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize CloudDeployClient: " + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_jobrun_get]