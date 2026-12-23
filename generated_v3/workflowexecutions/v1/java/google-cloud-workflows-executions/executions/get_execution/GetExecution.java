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

package com.google.cloud.workflowexecutions.v1;

// [START workflowexecutions_v1_executions_execution_get]
import com.google.cloud.workflows.executions.v1.Execution;
import com.google.cloud.workflows.executions.v1.ExecutionName;
import com.google.cloud.workflows.executions.v1.ExecutionsClient;
import java.io.IOException;

public class GetExecution {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String executionId = "example-execution-id";
    String workflowId = "example-workflow-id";
    getExecution(projectId, locationId, executionId, workflowId);
  }

  public static void getExecution(
      String projectId, String locationId, String executionId, String workflowId)
      throws IOException {
    // Initialize client for sending requests.
    try (ExecutionsClient executionsClient = ExecutionsClient.create()) {
      String name = ExecutionName.format(projectId, locationId, workflowId, executionId);
      Execution execution = executionsClient.getExecution(name);

      System.out.println("Execution name: " + execution.getName());
      System.out.println("Execution state: " + execution.getState());
      System.out.println("Execution result: " + execution.getResult());
    }
  }
}
// [END workflowexecutions_v1_executions_execution_get]