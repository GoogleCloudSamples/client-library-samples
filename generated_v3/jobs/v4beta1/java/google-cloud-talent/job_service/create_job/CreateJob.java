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

// [START jobs_v4beta1_jobservice_job_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4beta1.Job;
import com.google.cloud.talent.v4beta1.JobServiceClient;

public class CreateJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    String companyId = "example-company_id";
    createJob(projectId, tenantId, companyId);
  }

  public static void createJob(String projectId, String tenantId, String companyId)
      throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      String parent = String.format("projects/%s/tenants/%s", projectId, tenantId);
      Job job =
          Job.newBuilder()
              .setCompany(
                  String.format(
                      "projects/%s/tenants/%s/companies/%s", projectId, tenantId, companyId))
              .setRequisitionId("job-requisition-1")
              .setTitle("Software Engineer")
              .setDescription("Sample job posting for a software engineer.")
              .build();

      Job response = client.createJob(parent, job);
      System.out.println("Created job: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateJob request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_jobservice_job_create]