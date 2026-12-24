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

package com.google.cloud.talent.v4beta1;

// [START jobs_v4beta1_jobservice_job_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.talent.v4beta1.Job;
import com.google.cloud.talent.v4beta1.JobName;
import com.google.cloud.talent.v4beta1.JobServiceClient;
import java.io.IOException;

public class GetJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    String jobId = "example-job-id";
    getJob(projectId, tenantId, jobId);
  }

  public static void getJob(String projectId, String tenantId, String jobId) throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      String name = JobName.ofProjectTenantJobName(projectId, tenantId, jobId).toString();

      Job job = client.getJob(name);

      System.out.println("Job name: " + job.getName());
      System.out.println("Job title: " + job.getTitle());
      System.out.println("Job description: " + job.getDescription());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetJob request failed for job "
              + jobId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_jobservice_job_get]