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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_jobcontroller_job_cancel]
import com.google.cloud.dataproc.v1.CancelJobRequest;
import com.google.cloud.dataproc.v1.Job;
import com.google.cloud.dataproc.v1.JobControllerClient;
import com.google.cloud.dataproc.v1.JobControllerSettings;

public class CancelJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String region = "example-region";
    String jobId = "example-job_id";
    cancelJob(projectId, region, jobId);
  }

  public static void cancelJob(String projectId, String region, String jobId) throws Exception {
    JobControllerSettings settings =
        JobControllerSettings.newBuilder()
            .setEndpoint(region + "-dataproc.googleapis.com:443")
            .build();
    try (JobControllerClient client = JobControllerClient.create(settings)) {
      CancelJobRequest request =
          CancelJobRequest.newBuilder()
              .setProjectId(projectId)
              .setRegion(region)
              .setJobId(jobId)
              .build();

      Job response = client.cancelJob(request);
      System.out.println("Job ID: " + response.getReference().getJobId());
      System.out.println("Job state: " + response.getStatus().getState());
    }
  }
}
// [END dataproc_v1_jobcontroller_job_cancel]