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

// [START dataflow_v1beta3_metricsv1beta3_jobexecutiondetails_get]
import com.google.dataflow.v1beta3.MetricsV1Beta3Client;
import com.google.dataflow.v1beta3.GetJobExecutionDetailsRequest;
import com.google.dataflow.v1beta3.StageSummary;

public class GetJobExecutionDetails {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String jobId = "example-job-id";
    getJobExecutionDetails(projectId, locationId, jobId);
  }

  public static void getJobExecutionDetails(String projectId, String locationId, String jobId)
      throws Exception {
    try (MetricsV1Beta3Client client = MetricsV1Beta3Client.create()) {
      GetJobExecutionDetailsRequest request =
          GetJobExecutionDetailsRequest.newBuilder()
              .setProjectId(projectId)
              .setLocation(locationId)
              .setJobId(jobId)
              .build();

      MetricsV1Beta3Client.GetJobExecutionDetailsPagedResponse response =
          client.getJobExecutionDetails(request);

      int stageCount = 0;
      for (StageSummary stage : response.iterateAll()) {
        System.out.printf("Stage ID: %s, State: %s%n", stage.getStageId(), stage.getState());
        stageCount++;
      }
      System.out.printf(
          "Job ID: %s, Location: %s, Stages found: %d%n", jobId, locationId, stageCount);
    }
  }
}
// [END dataflow_v1beta3_metricsv1beta3_jobexecutiondetails_get]