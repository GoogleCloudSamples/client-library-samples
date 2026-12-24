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

package com.google.cloud.talent.v4;

// [START jobs_v4_jobservice_job_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.Job;
import com.google.cloud.talent.v4.JobName;
import com.google.cloud.talent.v4.JobServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    String jobId = "example-job_id";
    updateJob(projectId, tenantId, jobId);
  }

  public static void updateJob(String projectId, String tenantId, String jobId) throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      Job job =
          Job.newBuilder()
              .setName(JobName.of(projectId, tenantId, jobId).toString())
              .setDescription("Updated job description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Job response = client.updateJob(job, updateMask);
      System.out.println("Job updated successfully: " + response.getName());
      System.out.println("Updated description: " + response.getDescription());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateJob request failed for job "
              + jobId
              + " under tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4_jobservice_job_update]