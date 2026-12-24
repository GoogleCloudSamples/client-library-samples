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

// [START jobs_v4beta1_jobservice_job_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4beta1.JobName;
import com.google.cloud.talent.v4beta1.JobServiceClient;
import java.io.IOException;

public class DeleteJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    String jobId = "example-job_id";
    deleteJob(projectId, tenantId, jobId);
  }

  public static void deleteJob(String projectId, String tenantId, String jobId) throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      String name = JobName.ofProjectTenantJobName(projectId, tenantId, jobId).toString();
      client.deleteJob(name);
      System.out.println("Job deleted successfully: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteJob request failed for job "
              + jobId
              + " in tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_jobservice_job_delete]