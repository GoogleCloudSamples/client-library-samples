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

// [START run_v2_executions_execution_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import java.io.IOException;

public class GetExecution {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String jobId = "example-job_id";
    String executionId = "example-execution_id";
    getExecution(projectId, locationId, jobId, executionId);
  }

  public static void getExecution(
      String projectId, String locationId, String jobId, String executionId) throws Exception {
    try (ExecutionsClient client = ExecutionsClient.create()) {
      String name = ExecutionName.of(projectId, locationId, jobId, executionId).toString();
      Execution execution = client.getExecution(name);
      System.out.println("Execution Name: " + execution.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetExecution request failed for execution "
              + executionId
              + " of job "
              + jobId
              + " in "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END run_v2_executions_execution_get]