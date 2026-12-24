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

// [START jobs_v4beta1_jobservice_jobs_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4beta1.Job;
import com.google.cloud.talent.v4beta1.JobQuery;
import com.google.cloud.talent.v4beta1.JobServiceClient;
import com.google.cloud.talent.v4beta1.JobServiceClient.SearchJobsPagedResponse;
import com.google.cloud.talent.v4beta1.RequestMetadata;
import com.google.cloud.talent.v4beta1.SearchJobsRequest;
import com.google.cloud.talent.v4beta1.SearchJobsResponse;
import com.google.cloud.talent.v4beta1.TenantName;
import java.io.IOException;

public class SearchJobs {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    searchJobs(projectId, tenantId);
  }

  public static void searchJobs(String projectId, String tenantId) {
    try (JobServiceClient client = JobServiceClient.create()) {
      String parent = TenantName.of(projectId, tenantId).toString();
      RequestMetadata requestMetadata =
          RequestMetadata.newBuilder()
              .setDomain("foo.com")
              .setSessionId("example-session-id")
              .setUserId("example-user-id")
              .build();
      JobQuery jobQuery = JobQuery.newBuilder().setQuery("Software Engineer").build();

      SearchJobsRequest request =
          SearchJobsRequest.newBuilder()
              .setParent(parent)
              .setRequestMetadata(requestMetadata)
              .setJobQuery(jobQuery)
              .build();

      SearchJobsPagedResponse response = client.searchJobs(request);
      for (SearchJobsResponse.MatchingJob matchingJob : response.iterateAll()) {
        Job job = matchingJob.getJob();
        System.out.println("Job name: " + job.getName());
        System.out.println("Job title: " + job.getTitle());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchJobs request failed for tenant "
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
// [END jobs_v4beta1_jobservice_jobs_search]