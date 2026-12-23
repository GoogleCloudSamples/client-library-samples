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

// [START dataproc_v1_jobcontroller_jobs_list]
import com.google.cloud.dataproc.v1.Job;
import com.google.cloud.dataproc.v1.JobControllerClient;
import com.google.cloud.dataproc.v1.JobControllerSettings;

public class ListJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String region = "example-region";
    listJobs(projectId, region);
  }

  public static void listJobs(String projectId, String region) throws Exception {
    // Configure the regional endpoint required by the Dataproc API
    String endpoint = String.format("%s-dataproc.googleapis.com:443", region);
    JobControllerSettings jobControllerSettings =
        JobControllerSettings.newBuilder().setEndpoint(endpoint).build();

    try (JobControllerClient client = JobControllerClient.create(jobControllerSettings)) {
      // List and display all jobs in the specified project and region
      for (Job job : client.listJobs(projectId, region).iterateAll()) {
        System.out.printf(
            "Job ID: %s, State: %s%n",
            job.getReference().getJobId(),
            job.getStatus().getState());
      }
    }
  }
}
// [END dataproc_v1_jobcontroller_jobs_list]