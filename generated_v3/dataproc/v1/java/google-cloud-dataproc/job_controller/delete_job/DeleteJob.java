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

// [START dataproc_v1_jobcontroller_job_delete]
import com.google.cloud.dataproc.v1.JobControllerClient;
import com.google.cloud.dataproc.v1.JobControllerSettings;
import java.io.IOException;

public class DeleteJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String region = "example-region";
    String jobId = "example-job_id";
    deleteJob(projectId, region, jobId);
  }

  public static void deleteJob(String projectId, String region, String jobId) throws Exception {
    // Configure the regional endpoint for the Dataproc JobController service.
    JobControllerSettings jobControllerSettings =
        JobControllerSettings.newBuilder()
            .setEndpoint(String.format("%s-dataproc.googleapis.com:443", region))
            .build();

    try (JobControllerClient client = JobControllerClient.create(jobControllerSettings)) {
      // The job must be in a terminal state (DONE, CANCELLED, or ERROR) to be deleted.
      client.deleteJob(projectId, region, jobId);
      System.out.printf("Successfully deleted job: %s%n", jobId);
    }
  }
}
// [END dataproc_v1_jobcontroller_job_delete]