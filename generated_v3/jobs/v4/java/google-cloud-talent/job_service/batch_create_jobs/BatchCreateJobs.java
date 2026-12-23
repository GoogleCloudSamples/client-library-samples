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

// [START jobs_v4_jobservice_jobs_batchcreate]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.BatchCreateJobsResponse;
import com.google.cloud.talent.v4.Job;
import com.google.cloud.talent.v4.JobResult;
import com.google.cloud.talent.v4.JobServiceClient;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

public class BatchCreateJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    String companyId = "example-company-id";
    batchCreateJobs(projectId, tenantId, companyId);
  }

  public static void batchCreateJobs(String projectId, String tenantId, String companyId)
      throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      String parent = String.format("projects/%s/tenants/%s", projectId, tenantId);
      String company = String.format("%s/companies/%s", parent, companyId);

      Job job1 =
          Job.newBuilder()
              .setCompany(company)
              .setRequisitionId(UUID.randomUUID().toString())
              .setTitle("Software Engineer")
              .setDescription("Qualifications and responsibilities for the role.")
              .build();

      Job job2 =
          Job.newBuilder()
              .setCompany(company)
              .setRequisitionId(UUID.randomUUID().toString())
              .setTitle("Product Manager")
              .setDescription("Qualifications and responsibilities for the role.")
              .build();

      List<Job> jobs = Arrays.asList(job1, job2);

      // Wait for the batch create operation to complete.
      BatchCreateJobsResponse response = client.batchCreateJobsAsync(parent, jobs).get();
      for (JobResult result : response.getJobResultsList()) {
        System.out.println("Created job: " + result.getJob().getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchCreateJobs request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: BatchCreateJobs operation failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: BatchCreateJobs operation interrupted for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    }
  }
}
// [END jobs_v4_jobservice_jobs_batchcreate]