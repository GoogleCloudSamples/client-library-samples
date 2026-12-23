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

package com.google.cloud.batch.v1alpha;

// [START batch_v1alpha_batchservice_job_cancel]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.batch.v1alpha.BatchServiceClient;
import java.util.concurrent.TimeUnit;

public class CancelJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String jobId = "example-job-id";
    cancelJob(projectId, locationId, jobId);
  }

  public static void cancelJob(String projectId, String locationId, String jobId) throws Exception {
    try (BatchServiceClient client = BatchServiceClient.create()) {
      String name = String.format("projects/%s/locations/%s/jobs/%s", projectId, locationId, jobId);

      // CancelJob is a long-running operation; wait for it to complete.
      // Use getPollingFuture() to avoid an unpacking mismatch where the Batch service
      // returns a Job message in the Operation response instead of CancelJobResponse.
      client.cancelJobAsync(name).getPollingFuture().get(5, TimeUnit.MINUTES);
      System.out.println("Job cancelled successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CancelJob request failed for job "
              + jobId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END batch_v1alpha_batchservice_job_cancel]