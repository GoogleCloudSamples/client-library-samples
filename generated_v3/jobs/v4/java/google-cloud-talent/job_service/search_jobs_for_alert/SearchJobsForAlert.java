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

// [START jobs_v4_jobservice_jobsforalert_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.JobServiceClient;
import com.google.cloud.talent.v4.RequestMetadata;
import com.google.cloud.talent.v4.SearchJobsRequest;
import com.google.cloud.talent.v4.SearchJobsResponse;
import com.google.cloud.talent.v4.TenantName;
import java.io.IOException;

public class SearchJobsForAlert {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    searchJobsForAlert(projectId, tenantId);
  }

  public static void searchJobsForAlert(String projectId, String tenantId) throws Exception {
    try (JobServiceClient client = JobServiceClient.create()) {
      RequestMetadata requestMetadata =
          RequestMetadata.newBuilder()
              .setDomain("careers.company.com")
              .setSessionId("session0")
              .setUserId("user0")
              .build();
      String parent = TenantName.of(projectId, tenantId).toString();

      SearchJobsRequest request =
          SearchJobsRequest.newBuilder()
              .setParent(parent)
              .setRequestMetadata(requestMetadata)
              .build();

      SearchJobsResponse response = client.searchJobsForAlert(request);
      for (SearchJobsResponse.MatchingJob matchingJob : response.getMatchingJobsList()) {
        System.out.println("Job found: " + matchingJob.getJob().getName());
        System.out.println("Job title: " + matchingJob.getJob().getTitle());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchJobsForAlert request failed for tenant "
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
// [END jobs_v4_jobservice_jobsforalert_search]