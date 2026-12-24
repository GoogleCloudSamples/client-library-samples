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

// [START batch_v1_batchservice_task_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.batch.v1.BatchServiceClient;
import com.google.cloud.batch.v1.Task;
import com.google.cloud.batch.v1.TaskName;
import java.io.IOException;

public class GetTask {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String jobId = "example-job_id";
    String taskGroupId = "example-task_group_id";
    String taskId = "example-task_id";
    getTask(projectId, locationId, jobId, taskGroupId, taskId);
  }

  public static void getTask(
      String projectId, String locationId, String jobId, String taskGroupId, String taskId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (BatchServiceClient client = BatchServiceClient.create()) {
      String name = TaskName.of(projectId, locationId, jobId, taskGroupId, taskId).toString();

      Task response = client.getTask(name);

      System.out.println("Retrieved task: " + response.getName());
      System.out.println("Task state: " + response.getStatus().getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetTask request failed for task %s in task group %s of job %s in project %s"
                  + " and location %s: %s",
              taskId, taskGroupId, jobId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create BatchServiceClient: " + e.getMessage());
    }
  }
}
// [END batch_v1_batchservice_task_get]