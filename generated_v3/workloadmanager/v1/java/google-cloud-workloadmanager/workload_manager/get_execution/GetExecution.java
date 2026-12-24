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

package com.google.cloud.workloadmanager.v1;

// [START workloadmanager_v1_workloadmanager_execution_get]
import com.google.cloud.workloadmanager.v1.Execution;
import com.google.cloud.workloadmanager.v1.ExecutionName;
import com.google.cloud.workloadmanager.v1.WorkloadManagerClient;
import com.google.cloud.workloadmanager.v1.WorkloadManagerSettings;
import java.io.IOException;

public class GetExecution {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String evaluationId = "example-evaluation-id";
    String executionId = "example-execution-id";
    getExecution(projectId, locationId, evaluationId, executionId);
  }

  public static void getExecution(
      String projectId, String locationId, String evaluationId, String executionId)
      throws IOException {
    // Initialize client using HTTP/JSON transport that will be closed when the block terminates.
    WorkloadManagerSettings settings = WorkloadManagerSettings.newHttpJsonBuilder().build();
    try (WorkloadManagerClient client = WorkloadManagerClient.create(settings)) {
      String name = ExecutionName.of(projectId, locationId, evaluationId, executionId).toString();
      Execution execution = client.getExecution(name);

      System.out.println("Execution retrieved: " + execution.getName());
      System.out.println("Execution state: " + execution.getState());
    }
  }
}
// [END workloadmanager_v1_workloadmanager_execution_get]