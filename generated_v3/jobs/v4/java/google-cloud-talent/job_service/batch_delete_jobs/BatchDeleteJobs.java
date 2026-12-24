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

// [START jobs_v4_jobservice_jobs_batchdelete]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.BatchDeleteJobsResponse;
import com.google.cloud.talent.v4.JobServiceClient;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class BatchDeleteJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    String jobId = "example-job_id";
    batchDeleteJobs(projectId, tenantId, jobId);
  }

  public static void batchDeleteJobs(String projectId, String tenantId, String jobId)
      throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      String parent = String.format("projects/%s/tenants/%s", projectId, tenantId);
      List<String> names =
          Collections.singletonList(
              String.format("projects/%s/tenants/%s/jobs/%s", projectId, tenantId, jobId));

      // BatchDeleteJobs is a long-running operation; wait for it to complete.
      BatchDeleteJobsResponse response =
          client.batchDeleteJobsAsync(parent, names).get(5, TimeUnit.MINUTES);
      System.out.println("Batch delete jobs operation completed successfully.");
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: BatchDeleteJobs request failed for job %s under tenant %s in project %s: %s",
              jobId, tenantId, projectId, e.getMessage()));
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: BatchDeleteJobs operation timed out or failed for job %s under tenant %s in project %s: %s",
              jobId, tenantId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: JobServiceClient creation failed for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END jobs_v4_jobservice_jobs_batchdelete]