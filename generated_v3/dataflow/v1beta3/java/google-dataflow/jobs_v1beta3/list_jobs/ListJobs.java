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

package com.google.dataflow.v1beta3;

// [START dataflow_v1beta3_jobsv1beta3_jobs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.dataflow.v1beta3.Job;
import com.google.dataflow.v1beta3.JobsV1Beta3Client;
import com.google.dataflow.v1beta3.ListJobsRequest;
import java.io.IOException;

public class ListJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listJobs(projectId, locationId);
  }

  public static void listJobs(String projectId, String locationId) throws Exception {
    try (JobsV1Beta3Client client = JobsV1Beta3Client.create()) {
      ListJobsRequest request =
          ListJobsRequest.newBuilder()
              .setProjectId(projectId)
              .setLocation(locationId)
              .build();

      for (Job job : client.listJobs(request).iterateAll()) {
        System.out.println(
            "Job ID: " + job.getId() + ", Name: " + job.getName() + ", State: " + job.getCurrentState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListJobs request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataflow_v1beta3_jobsv1beta3_jobs_list]