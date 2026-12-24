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

package com.google.cloud.run.v2;

// [START run_v2_jobs_jobs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.run.v2.Job;
import com.google.cloud.run.v2.JobsClient;
import com.google.cloud.run.v2.ListJobsRequest;
import java.io.IOException;

public class ListJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    listJobs(projectId, locationId);
  }

  public static void listJobs(String projectId, String locationId) throws Exception {
    try (JobsClient client = JobsClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListJobsRequest request = ListJobsRequest.newBuilder().setParent(parent).build();

      for (Job job : client.listJobs(request).iterateAll()) {
        System.out.println("Job name: " + job.getName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the project and location exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListJobs request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END run_v2_jobs_jobs_list]