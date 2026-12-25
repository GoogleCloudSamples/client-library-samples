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

// [START jobs_v4_jobservice_job_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.CompanyName;
import com.google.cloud.talent.v4.Job;
import com.google.cloud.talent.v4.JobServiceClient;
import com.google.cloud.talent.v4.TenantName;
import java.io.IOException;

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
      String parent = TenantName.of(projectId, tenantId).toString();
      Job job =
          Job.newBuilder()
              .setCompany(CompanyName.of(projectId, tenantId, companyId).toString())
              .setTitle("Software Engineer")
              .setRequisitionId("example-requisition-1234")
              .setDescription("Design, develop, and deploy scalable cloud applications.")
              .build();

      try {
        Job response = client.createJob(parent, job);
        System.out.println("Created job: " + response.getName());
      } catch (ApiException e) {
        System.err.println(
            "Error: CreateJob request failed for company "
                + companyId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END jobs_v4_jobservice_job_create]