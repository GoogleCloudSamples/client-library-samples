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

package com.google.cloud.video.transcoder.v1;

// [START transcoder_v1_transcoderservice_jobs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.video.transcoder.v1.Job;
import com.google.cloud.video.transcoder.v1.TranscoderServiceClient;
import java.io.IOException;

public class ListJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listJobs(projectId, locationId);
  }

  public static void listJobs(String projectId, String locationId) throws Exception {
    try (TranscoderServiceClient client = TranscoderServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (Job job : client.listJobs(parent).iterateAll()) {
        System.out.println("Job: " + job.getName());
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
// [END transcoder_v1_transcoderservice_jobs_list]