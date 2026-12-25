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

// [START jobs_v4beta1_jobservice_job_update]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    String jobId = "example-job-id";
    updateJob(projectId, tenantId, jobId);
  }

  public static void updateJob(String projectId, String tenantId, String jobId) throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      Job job =
          Job.newBuilder()
              .setName(JobName.ofProjectTenantJobName(projectId, tenantId, jobId).toString())
              .setDescription("Updated job description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      UpdateJobRequest request =
          UpdateJobRequest.newBuilder()
              .setJob(job)
              .setUpdateMask(updateMask)
              .build();

      Job response = client.updateJob(request);
      System.out.println("Updated job name: " + response.getName());
      System.out.println("Updated description: " + response.getDescription());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateJob request failed for job "
              + jobId
              + " in tenant "
              + tenantId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_jobservice_job_update]