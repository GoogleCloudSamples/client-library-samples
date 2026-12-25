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

// [START jobs_v4beta1_jobservice_jobsforalert_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4beta1.JobServiceClient;
import com.google.cloud.talent.v4beta1.RequestMetadata;
import com.google.cloud.talent.v4beta1.SearchJobsRequest;
import com.google.cloud.talent.v4beta1.SearchJobsResponse;
import com.google.cloud.talent.v4beta1.TenantName;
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
              .setDomain("careers.talent.com")
              .setSessionId("session1234")
              .setUserId("user1234")
              .build();
      String parent = TenantName.of(projectId, tenantId).toString();

      SearchJobsRequest request =
          SearchJobsRequest.newBuilder()
              .setParent(parent)
              .setRequestMetadata(requestMetadata)
              .build();

      for (SearchJobsResponse.MatchingJob matchingJob :
          client.searchJobsForAlert(request).iterateAll()) {
        System.out.println("Job name: " + matchingJob.getJob().getName());
        System.out.println("Job summary: " + matchingJob.getJobSummary());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchJobsForAlert request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_jobservice_jobsforalert_search]