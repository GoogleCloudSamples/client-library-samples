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

// [START jobs_v4beta1_jobservice_jobs_batchdelete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.talent.v4beta1.JobServiceClient;

public class BatchDeleteJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    String companyId = "example-company_id";
    batchDeleteJobs(projectId, tenantId, companyId);
  }

  public static void batchDeleteJobs(String projectId, String tenantId, String companyId)
      throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      String parent = String.format("projects/%s/tenants/%s", projectId, tenantId);
      String filter =
          String.format(
              "companyName = \"projects/%s/tenants/%s/companies/%s\" AND requisitionId = \"job1\"",
              projectId, tenantId, companyId);

      client.batchDeleteJobs(parent, filter);
      System.out.println("Batch delete jobs completed successfully.");
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the tenant and company exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchDeleteJobs request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_jobservice_jobs_batchdelete]