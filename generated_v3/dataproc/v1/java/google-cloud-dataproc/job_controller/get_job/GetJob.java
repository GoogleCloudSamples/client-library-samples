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

// [START dataproc_v1_jobcontroller_job_get]
import com.google.cloud.dataproc.v1.Job;
import com.google.cloud.dataproc.v1.JobControllerClient;
import com.google.cloud.dataproc.v1.JobControllerSettings;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class GetJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String region = "example-region";
    String jobId = "example-job_id";
    getJob(projectId, region, jobId);
  }

  /** Retrieves a Dataproc job by project ID, region, and job ID. */
  public static void getJob(String projectId, String region, String jobId) throws Exception {
    JobControllerSettings.Builder settingsBuilder = JobControllerSettings.newBuilder();
    if ("global".equals(region)) {
      settingsBuilder.setEndpoint("dataproc.googleapis.com:443");
    } else {
      settingsBuilder.setEndpoint(region + "-dataproc.googleapis.com:443");
    }
    try (JobControllerClient client = JobControllerClient.create(settingsBuilder.build())) {
      Job job = client.getJob(projectId, region, jobId);
      System.out.println("Job retrieved successfully: " + job.getReference().getJobId());
      System.out.println("Job status: " + job.getStatus().getState());
    }
  }
}
// [END dataproc_v1_jobcontroller_job_get]