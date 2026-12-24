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

package com.google.cloud.batch.v1;

// [START batch_v1_batchservice_jobs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.batch.v1.BatchServiceClient;
import com.google.cloud.batch.v1.Job;
import com.google.cloud.batch.v1.ListJobsRequest;
import java.io.IOException;

public class ListJobs {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    if (args.length >= 2) {
      projectId = args[0];
      locationId = args[1];
    }
    listJobs(projectId, locationId);
  }

  public static void listJobs(String projectId, String locationId) throws IOException {
    try (BatchServiceClient client = BatchServiceClient.create()) {
      // Construct parent resource path from project and location identifiers.
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListJobsRequest request = ListJobsRequest.newBuilder().setParent(parent).build();

      for (Job job : client.listJobs(request).iterateAll()) {
        System.out.println(job.getName());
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
// [END batch_v1_batchservice_jobs_list]