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

package com.google.cloud.clouddms.v1;

// [START datamigration_v1_datamigrationservice_backgroundjobs_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.clouddms.v1.BackgroundJobLogEntry;
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.SearchBackgroundJobsRequest;
import com.google.cloud.clouddms.v1.SearchBackgroundJobsResponse;

public class SearchBackgroundJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String conversionWorkspaceId = "example-conversion_workspace_id";
    searchBackgroundJobs(projectId, locationId, conversionWorkspaceId);
  }

  public static void searchBackgroundJobs(
      String projectId, String locationId, String conversionWorkspaceId) throws Exception {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      String conversionWorkspace =
          String.format(
              "projects/%s/locations/%s/conversionWorkspaces/%s",
              projectId, locationId, conversionWorkspaceId);

      SearchBackgroundJobsRequest request =
          SearchBackgroundJobsRequest.newBuilder()
              .setConversionWorkspace(conversionWorkspace)
              .build();

      SearchBackgroundJobsResponse response = client.searchBackgroundJobs(request);

      for (BackgroundJobLogEntry job : response.getJobsList()) {
        System.out.printf(
            "Job ID: %s, Type: %s, State: %s%n",
            job.getId(), job.getJobType(), job.getCompletionState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchBackgroundJobs request failed for conversion workspace "
              + conversionWorkspaceId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END datamigration_v1_datamigrationservice_backgroundjobs_search]