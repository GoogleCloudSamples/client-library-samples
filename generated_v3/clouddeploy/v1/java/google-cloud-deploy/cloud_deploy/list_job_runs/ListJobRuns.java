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

// [START clouddeploy_v1_clouddeploy_jobruns_list]
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.JobRun;
import com.google.cloud.deploy.v1.RolloutName;

public class ListJobRuns {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String deliveryPipelineId = "example-delivery_pipeline_id";
    String releaseId = "example-release_id";
    String rolloutId = "example-rollout_id";
    listJobRuns(projectId, locationId, deliveryPipelineId, releaseId, rolloutId);
  }

  public static void listJobRuns(
      String projectId,
      String locationId,
      String deliveryPipelineId,
      String releaseId,
      String rolloutId)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String parent =
          RolloutName.of(projectId, locationId, deliveryPipelineId, releaseId, rolloutId)
              .toString();

      for (JobRun jobRun : client.listJobRuns(parent).iterateAll()) {
        System.out.println("Job Run Name: " + jobRun.getName());
        System.out.println("Job Run State: " + jobRun.getState());
        System.out.println("Job ID: " + jobRun.getJobId());
        System.out.println("Phase ID: " + jobRun.getPhaseId());
      }
    }
  }
}
// [END clouddeploy_v1_clouddeploy_jobruns_list]