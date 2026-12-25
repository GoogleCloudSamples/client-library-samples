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

// [START jobs_v4beta1_jobservice_jobs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4beta1.Job;
import com.google.cloud.talent.v4beta1.JobServiceClient;
import com.google.cloud.talent.v4beta1.ListJobsRequest;

public class ListJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    String companyId = "example-company-id";
    listJobs(projectId, tenantId, companyId);
  }

  public static void listJobs(String projectId, String tenantId, String companyId)
      throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      String filter =
          String.format(
              "companyName = \"projects/%s/tenants/%s/companies/%s\"",
              projectId,
              tenantId,
              companyId);
      String parent = String.format("projects/%s/tenants/%s", projectId, tenantId);

      ListJobsRequest request =
          ListJobsRequest.newBuilder()
              .setParent(parent)
              .setFilter(filter)
              .build();

      for (Job job : client.listJobs(request).iterateAll()) {
        System.out.println("Job name: " + job.getName());
        System.out.println("Job title: " + job.getTitle());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListJobs request failed for company %s under tenant %s in project %s: %s",
              companyId, tenantId, projectId, e.getMessage()));
    }
  }
}
// [END jobs_v4beta1_jobservice_jobs_list]