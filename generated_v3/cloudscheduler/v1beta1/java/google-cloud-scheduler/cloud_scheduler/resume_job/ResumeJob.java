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

package com.google.cloud.scheduler.v1beta1;

// [START cloudscheduler_v1beta1_cloudscheduler_resume_job]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.scheduler.v1beta1.CloudSchedulerClient;
import com.google.cloud.scheduler.v1beta1.Job;
import com.google.cloud.scheduler.v1beta1.JobName;
import java.io.IOException;

public class ResumeJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String jobId = "example-job_id";
    resumeJob(projectId, locationId, jobId);
  }

  public static void resumeJob(String projectId, String locationId, String jobId) throws Exception {
    try (CloudSchedulerClient client = CloudSchedulerClient.create()) {
      String name = JobName.of(projectId, locationId, jobId).toString();
      Job response = client.resumeJob(name);
      System.out.println("Job resumed successfully: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: ResumeJob request failed for job "
              + jobId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudscheduler_v1beta1_cloudscheduler_resume_job]