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

// [START jobs_v4_jobservice_jobs_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.JobQuery;
import com.google.cloud.talent.v4.JobServiceClient;
import com.google.cloud.talent.v4.RequestMetadata;
import com.google.cloud.talent.v4.SearchJobsRequest;
import com.google.cloud.talent.v4.SearchJobsResponse;
import com.google.cloud.talent.v4.TenantName;
import java.io.IOException;

public class SearchJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    searchJobs(projectId, tenantId);
  }

  public static void searchJobs(String projectId, String tenantId) throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      RequestMetadata requestMetadata =
          RequestMetadata.newBuilder()
              .setDomain("jobs.sample.net")
              .setSessionId("session-12345")
              .setUserId("user-67890")
              .build();
      String parent = TenantName.of(projectId, tenantId).toString();
      JobQuery jobQuery = JobQuery.newBuilder().setQuery("engineer").build();

      SearchJobsRequest request =
          SearchJobsRequest.newBuilder()
              .setParent(parent)
              .setRequestMetadata(requestMetadata)
              .setJobQuery(jobQuery)
              .build();

      SearchJobsResponse response = client.searchJobs(request);
      for (SearchJobsResponse.MatchingJob matchingJob : response.getMatchingJobsList()) {
        System.out.println("Job name: " + matchingJob.getJob().getName());
        System.out.println("Job title: " + matchingJob.getJob().getTitle());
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
// [END jobs_v4_jobservice_jobs_search]