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

// [START jobs_v4_jobservice_jobs_batchupdate]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.BatchUpdateJobsRequest;
import com.google.cloud.talent.v4.BatchUpdateJobsResponse;
import com.google.cloud.talent.v4.Job;
import com.google.cloud.talent.v4.JobName;
import com.google.cloud.talent.v4.JobResult;
import com.google.cloud.talent.v4.JobServiceClient;
import com.google.cloud.talent.v4.TenantName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class BatchUpdateJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    String jobId = "example-job_id";
    batchUpdateJobs(projectId, tenantId, jobId);
  }

  public static void batchUpdateJobs(String projectId, String tenantId, String jobId)
      throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      String parent = TenantName.of(projectId, tenantId).toString();
      Job job =
          Job.newBuilder()
              .setName(JobName.of(projectId, tenantId, jobId).toString())
              .setDescription("Updated job description")
              .build();
      List<Job> jobs = Collections.singletonList(job);
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      BatchUpdateJobsRequest request =
          BatchUpdateJobsRequest.newBuilder()
              .setParent(parent)
              .addAllJobs(jobs)
              .setUpdateMask(updateMask)
              .build();

      // BatchUpdateJobs is a long-running operation; block until completion
      BatchUpdateJobsResponse response = client.batchUpdateJobsAsync(request).get();

      System.out.println("Batch update completed successfully.");
      for (JobResult result : response.getJobResultsList()) {
        System.out.println("Updated job: " + result.getJob().getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchUpdateJobs request failed for job "
              + jobId
              + " in tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException e) {
      System.err.println(
          "Error: BatchUpdateJobs operation failed to complete for job "
              + jobId
              + " in tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create JobServiceClient: " + e.getMessage());
    }
  }
}
// [END jobs_v4_jobservice_jobs_batchupdate]