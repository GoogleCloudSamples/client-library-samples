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

package com.google.cloud.dataflow.v1beta3;

// [START dataflow_v1beta3_metricsv1beta3_stageexecutiondetails_get]
import com.google.dataflow.v1beta3.GetStageExecutionDetailsRequest;
import com.google.dataflow.v1beta3.MetricsV1Beta3Client;
import com.google.dataflow.v1beta3.WorkerDetails;
import java.io.IOException;

public class GetStageExecutionDetails {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String jobId = "example-job-id";
    String stageId = "example-stage-id";
    getStageExecutionDetails(projectId, locationId, jobId, stageId);
  }

  public static void getStageExecutionDetails(
      String projectId, String locationId, String jobId, String stageId) throws IOException {
    // Initialize client with Application Default Credentials
    try (MetricsV1Beta3Client client = MetricsV1Beta3Client.create()) {
      GetStageExecutionDetailsRequest request =
          GetStageExecutionDetailsRequest.newBuilder()
              .setProjectId(projectId)
              .setLocation(locationId)
              .setJobId(jobId)
              .setStageId(stageId)
              .build();

      // Retrieve execution metrics and worker assignments for the specified stage
      MetricsV1Beta3Client.GetStageExecutionDetailsPagedResponse response =
          client.getStageExecutionDetails(request);

      System.out.printf("Stage execution details for stage: %s%n", stageId);
      for (WorkerDetails worker : response.iterateAll()) {
        System.out.printf("Worker: %s%n", worker.getWorkerName());
        System.out.printf("Work items: %d%n", worker.getWorkItemsCount());
      }
    }
  }
}
// [END dataflow_v1beta3_metricsv1beta3_stageexecutiondetails_get]