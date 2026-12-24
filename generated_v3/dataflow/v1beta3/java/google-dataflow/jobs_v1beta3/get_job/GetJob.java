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

package com.google.dataflow.v1beta3;

// [START dataflow_v1beta3_jobsv1beta3_job_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.dataflow.v1beta3.GetJobRequest;
import com.google.dataflow.v1beta3.Job;
import com.google.dataflow.v1beta3.JobView;
import com.google.dataflow.v1beta3.JobsV1Beta3Client;
import java.io.IOException;

public class GetJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String jobId = "example-job-id";
    getJob(projectId, locationId, jobId);
  }

  public static void getJob(String projectId, String locationId, String jobId) throws Exception {
    try (JobsV1Beta3Client client = JobsV1Beta3Client.create()) {
      GetJobRequest request =
          GetJobRequest.newBuilder()
              .setProjectId(projectId)
              .setLocation(locationId)
              .setJobId(jobId)
              .setView(JobView.JOB_VIEW_SUMMARY)
              .build();

      Job response = client.getJob(request);

      System.out.println("Job ID: " + response.getId());
      System.out.println("Job Name: " + response.getName());
      System.out.println("Job State: " + response.getCurrentState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetJob request failed for job "
              + jobId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataflow_v1beta3_jobsv1beta3_job_get]